package com.gestioncommandes.dao;

import com.gestioncommandes.entity.OrderDetail;

import java.util.List;
import java.util.Optional;

public interface OrderDetailDao {

    List<OrderDetail> findAll();

    List<OrderDetail> findByOrderId(Long orderId);

    Optional<OrderDetail> findById(Long id);

    boolean existsByProductId(Long productId);

    OrderDetail save(OrderDetail detail);

    OrderDetail saveAndFlush(OrderDetail detail);
}
