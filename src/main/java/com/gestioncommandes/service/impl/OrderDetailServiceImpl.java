package com.gestioncommandes.service.impl;

import com.gestioncommandes.dao.OrderDao;
import com.gestioncommandes.dao.OrderDetailDao;
import com.gestioncommandes.dao.ProductDao;
import com.gestioncommandes.dto.OrderDetailRequest;
import com.gestioncommandes.dto.OrderDetailResponse;
import com.gestioncommandes.entity.Order;
import com.gestioncommandes.entity.OrderDetail;
import com.gestioncommandes.entity.Product;
import com.gestioncommandes.exception.ResourceNotFoundException;
import com.gestioncommandes.mapper.OrderDetailMapper;
import com.gestioncommandes.service.OrderDetailService;
import com.gestioncommandes.service.OrderTotals;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional
public class OrderDetailServiceImpl implements OrderDetailService {

    private final OrderDetailDao orderDetailDao;
    private final OrderDao orderDao;
    private final ProductDao productDao;

    public OrderDetailServiceImpl(OrderDetailDao orderDetailDao, OrderDao orderDao, ProductDao productDao) {
        this.orderDetailDao = orderDetailDao;
        this.orderDao = orderDao;
        this.productDao = productDao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderDetailResponse> findAll(Long orderId) {
        if (orderId != null) {
            getOrder(orderId);
        }
        List<OrderDetail> details = orderId == null
                ? orderDetailDao.findAll()
                : orderDetailDao.findByOrderId(orderId);
        return details.stream().map(OrderDetailMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public OrderDetailResponse findById(Long id) {
        return OrderDetailMapper.toResponse(getDetail(id));
    }

    @Override
    public OrderDetailResponse create(OrderDetailRequest request) {
        Order order = getOrder(request.orderId());
        Product product = getProduct(request.productId());
        OrderDetail detail = new OrderDetail();
        detail.setOrder(order);
        detail.setProduct(product);
        detail.setQuantite(request.quantite());
        detail.setPrix(priceOf(request, product));
        OrderDetail saved = orderDetailDao.saveAndFlush(detail);
        order.getDetails().add(saved);
        OrderTotals.apply(order);
        orderDao.saveAndFlush(order);
        return OrderDetailMapper.toResponse(saved);
    }

    @Override
    public OrderDetailResponse update(Long id, OrderDetailRequest request) {
        OrderDetail detail = getDetail(id);
        Order current = getOrder(detail.getOrder().getId());
        Order target = current.getId().equals(request.orderId()) ? current : getOrder(request.orderId());
        Product product = getProduct(request.productId());

        if (target != current) {
            current.getDetails().removeIf(item -> item.getId().equals(id));
            detail.setOrder(target);
            target.getDetails().add(detail);
        }

        detail.setProduct(product);
        detail.setQuantite(request.quantite());
        detail.setPrix(priceOf(request, product));
        OrderTotals.apply(current);
        if (target != current) {
            OrderTotals.apply(target);
            orderDao.save(target);
        }
        orderDao.save(current);
        return OrderDetailMapper.toResponse(orderDetailDao.save(detail));
    }

    @Override
    public void delete(Long id) {
        OrderDetail detail = getDetail(id);
        Order order = getOrder(detail.getOrder().getId());
        order.getDetails().removeIf(item -> item.getId().equals(id));
        OrderTotals.apply(order);
        orderDao.save(order);
    }

    private BigDecimal priceOf(OrderDetailRequest request, Product product) {
        BigDecimal price = request.prix() == null ? product.getPrice() : request.prix();
        return price.setScale(2, RoundingMode.HALF_UP);
    }

    private OrderDetail getDetail(Long id) {
        return orderDetailDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ligne de commande introuvable : " + id));
    }

    private Order getOrder(Long id) {
        return orderDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande introuvable : " + id));
    }

    private Product getProduct(Long id) {
        return productDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable : " + id));
    }
}
