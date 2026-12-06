package com.gestioncommandes.repository;

import com.gestioncommandes.entity.OrderDetail;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {

    @EntityGraph(attributePaths = {"order", "product"})
    @Override
    List<OrderDetail> findAll();

    @EntityGraph(attributePaths = {"order", "product"})
    List<OrderDetail> findByOrderId(Long orderId);

    boolean existsByProductId(Long productId);
}
