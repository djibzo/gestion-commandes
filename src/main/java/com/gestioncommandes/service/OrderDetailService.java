package com.gestioncommandes.service;

import com.gestioncommandes.dto.OrderDetailRequest;
import com.gestioncommandes.dto.OrderDetailResponse;

import java.util.List;

public interface OrderDetailService {

    List<OrderDetailResponse> findAll(Long orderId);

    OrderDetailResponse findById(Long id);

    OrderDetailResponse create(OrderDetailRequest request);

    OrderDetailResponse update(Long id, OrderDetailRequest request);

    void delete(Long id);
}
