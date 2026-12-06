package com.gestioncommandes.dao;

import com.gestioncommandes.entity.Order;

import java.util.List;
import java.util.Optional;

public interface OrderDao {

    List<Order> findAll();

    List<Order> findByClientId(Long clientId);

    Optional<Order> findById(Long id);

    boolean existsByClientId(Long clientId);

    Order save(Order order);

    Order saveAndFlush(Order order);

    void delete(Order order);
}
