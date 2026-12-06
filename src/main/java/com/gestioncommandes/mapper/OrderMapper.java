package com.gestioncommandes.mapper;

import com.gestioncommandes.dto.OrderResponse;
import com.gestioncommandes.entity.Order;

public final class OrderMapper {

    private OrderMapper() {
    }

    public static OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getDate(),
                order.getQuantity(),
                order.getTotalPrice(),
                order.getClient().getId()
        );
    }
}
