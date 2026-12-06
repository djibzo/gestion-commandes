package com.gestioncommandes.mapper;

import com.gestioncommandes.dto.ProductResponse;
import com.gestioncommandes.entity.Product;

public final class ProductMapper {

    private ProductMapper() {
    }

    public static ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getPrice());
    }
}
