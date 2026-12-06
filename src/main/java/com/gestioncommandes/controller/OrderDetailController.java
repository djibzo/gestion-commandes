package com.gestioncommandes.controller;

import com.gestioncommandes.dto.OrderDetailRequest;
import com.gestioncommandes.dto.OrderDetailResponse;
import com.gestioncommandes.service.OrderDetailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order-details")
public class OrderDetailController {

    private final OrderDetailService orderDetailService;

    public OrderDetailController(OrderDetailService orderDetailService) {
        this.orderDetailService = orderDetailService;
    }

    @GetMapping
    public List<OrderDetailResponse> findAll(@RequestParam(required = false) Long orderId) {
        return orderDetailService.findAll(orderId);
    }

    @GetMapping("/{id}")
    public OrderDetailResponse findById(@PathVariable Long id) {
        return orderDetailService.findById(id);
    }

    @PostMapping
    public ResponseEntity<OrderDetailResponse> create(@Valid @RequestBody OrderDetailRequest request) {
        OrderDetailResponse response = orderDetailService.create(request);
        return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest()
                        .path("/{id}")
                        .buildAndExpand(response.id())
                        .toUri())
                .body(response);
    }

    @PutMapping("/{id}")
    public OrderDetailResponse update(@PathVariable Long id, @Valid @RequestBody OrderDetailRequest request) {
        return orderDetailService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderDetailService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
