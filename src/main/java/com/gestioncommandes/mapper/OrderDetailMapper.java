package com.gestioncommandes.mapper;

import com.gestioncommandes.dto.OrderDetailResponse;
import com.gestioncommandes.entity.OrderDetail;

public final class OrderDetailMapper {

    private OrderDetailMapper() {
    }

    public static OrderDetailResponse toResponse(OrderDetail detail) {
        return new OrderDetailResponse(
                detail.getId(),
                detail.getPrix(),
                detail.getQuantite(),
                detail.getOrder().getId(),
                detail.getProduct().getId()
        );
    }
}
