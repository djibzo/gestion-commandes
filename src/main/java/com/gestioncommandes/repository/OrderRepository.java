package com.gestioncommandes.repository;

import com.gestioncommandes.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @EntityGraph(attributePaths = "client")
    @Override
    List<Order> findAll();

    @EntityGraph(attributePaths = {"client", "details"})
    @Override
    Optional<Order> findById(Long id);

    @EntityGraph(attributePaths = "client")
    List<Order> findByClientId(Long clientId);

    boolean existsByClientId(Long clientId);
}
