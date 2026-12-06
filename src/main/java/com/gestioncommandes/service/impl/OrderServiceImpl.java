package com.gestioncommandes.service.impl;

import com.gestioncommandes.dao.ClientDao;
import com.gestioncommandes.dao.OrderDao;
import com.gestioncommandes.dto.OrderRequest;
import com.gestioncommandes.dto.OrderResponse;
import com.gestioncommandes.entity.Client;
import com.gestioncommandes.entity.Order;
import com.gestioncommandes.exception.ResourceNotFoundException;
import com.gestioncommandes.mapper.OrderMapper;
import com.gestioncommandes.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderDao orderDao;
    private final ClientDao clientDao;

    public OrderServiceImpl(OrderDao orderDao, ClientDao clientDao) {
        this.orderDao = orderDao;
        this.clientDao = clientDao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> findAll(Long clientId) {
        if (clientId != null) {
            getClient(clientId);
        }
        List<Order> orders = clientId == null ? orderDao.findAll() : orderDao.findByClientId(clientId);
        return orders.stream().map(OrderMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse findById(Long id) {
        return OrderMapper.toResponse(getOrder(id));
    }

    @Override
    public OrderResponse create(OrderRequest request) {
        Order order = new Order();
        order.setQuantity(0);
        order.setTotalPrice(BigDecimal.ZERO.setScale(2));
        apply(order, request);
        return OrderMapper.toResponse(orderDao.save(order));
    }

    @Override
    public OrderResponse update(Long id, OrderRequest request) {
        Order order = getOrder(id);
        apply(order, request);
        return OrderMapper.toResponse(orderDao.save(order));
    }

    @Override
    public void delete(Long id) {
        Order order = getOrder(id);
        orderDao.delete(order);
    }

    private void apply(Order order, OrderRequest request) {
        order.setDate(request.date());
        order.setClient(getClient(request.clientId()));
    }

    private Order getOrder(Long id) {
        return orderDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande introuvable : " + id));
    }

    private Client getClient(Long id) {
        return clientDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + id));
    }
}
