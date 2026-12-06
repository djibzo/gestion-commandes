package com.gestioncommandes.service.impl;

import com.gestioncommandes.dao.OrderDetailDao;
import com.gestioncommandes.dao.ProductDao;
import com.gestioncommandes.dto.ProductRequest;
import com.gestioncommandes.dto.ProductResponse;
import com.gestioncommandes.entity.Product;
import com.gestioncommandes.exception.ConflictException;
import com.gestioncommandes.exception.ResourceNotFoundException;
import com.gestioncommandes.mapper.ProductMapper;
import com.gestioncommandes.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;
    private final OrderDetailDao orderDetailDao;

    public ProductServiceImpl(ProductDao productDao, OrderDetailDao orderDetailDao) {
        this.productDao = productDao;
        this.orderDetailDao = orderDetailDao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return productDao.findAll().stream().map(ProductMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return ProductMapper.toResponse(getProduct(id));
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = new Product();
        apply(product, request);
        return ProductMapper.toResponse(productDao.save(product));
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = getProduct(id);
        apply(product, request);
        return ProductMapper.toResponse(productDao.save(product));
    }

    @Override
    public void delete(Long id) {
        Product product = getProduct(id);
        if (orderDetailDao.existsByProductId(id)) {
            throw new ConflictException("Impossible de supprimer un produit référencé par une ligne de commande");
        }
        productDao.delete(product);
    }

    private Product getProduct(Long id) {
        return productDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable : " + id));
    }

    private void apply(Product product, ProductRequest request) {
        product.setName(request.name().trim());
        product.setPrice(request.price().setScale(2, RoundingMode.HALF_UP));
    }
}
