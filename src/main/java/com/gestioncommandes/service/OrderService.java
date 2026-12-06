package com.gestioncommandes.service;

import com.gestioncommandes.dto.OrderRequest;
import com.gestioncommandes.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    List<OrderResponse> findAll(Long clientId);

    OrderResponse findById(Long id);

    OrderResponse create(OrderRequest request);

    OrderResponse update(Long id, OrderRequest request);

    void delete(Long id);
}
