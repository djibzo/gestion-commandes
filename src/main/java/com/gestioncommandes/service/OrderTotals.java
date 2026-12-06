package com.gestioncommandes.service;

import com.gestioncommandes.entity.Order;
import com.gestioncommandes.entity.OrderDetail;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class OrderTotals {

    private OrderTotals() {
    }

    public static void apply(Order order) {
        int quantity = 0;
        BigDecimal total = BigDecimal.ZERO;
        for (OrderDetail detail : order.getDetails()) {
            quantity += detail.getQuantite();
            total = total.add(detail.getPrix().multiply(BigDecimal.valueOf(detail.getQuantite())));
        }
        order.setQuantity(quantity);
        order.setTotalPrice(total.setScale(2, RoundingMode.HALF_UP));
    }
}
