package com.gestioncommandes.dao.impl;

import com.gestioncommandes.dao.OrderDetailDao;
import com.gestioncommandes.entity.OrderDetail;
import com.gestioncommandes.repository.OrderDetailRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderDetailDaoImpl implements OrderDetailDao {

    private final OrderDetailRepository orderDetailRepository;

    public OrderDetailDaoImpl(OrderDetailRepository orderDetailRepository) {
        this.orderDetailRepository = orderDetailRepository;
    }

    @Override
    public List<OrderDetail> findAll() {
        return orderDetailRepository.findAll();
    }

    @Override
    public List<OrderDetail> findByOrderId(Long orderId) {
        return orderDetailRepository.findByOrderId(orderId);
    }

    @Override
    public Optional<OrderDetail> findById(Long id) {
        return orderDetailRepository.findById(id);
    }

    @Override
    public boolean existsByProductId(Long productId) {
        return orderDetailRepository.existsByProductId(productId);
    }

    @Override
    public OrderDetail save(OrderDetail detail) {
        return orderDetailRepository.save(detail);
    }

    @Override
    public OrderDetail saveAndFlush(OrderDetail detail) {
        return orderDetailRepository.saveAndFlush(detail);
    }
}
