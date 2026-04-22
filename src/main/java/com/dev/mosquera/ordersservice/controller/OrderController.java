package com.dev.mosquera.ordersservice.controller;

import com.dev.mosquera.ordersservice.domain.Order;
import com.dev.mosquera.ordersservice.service.IOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final IOrderService service;

    public OrderController(IOrderService service) {
        this.service = service;
    }

    @PostMapping("create")
    public ResponseEntity<Order> create(@RequestBody Order orderToSave) {
        Order orderSaved = service.createOrder(orderToSave);
        return ResponseEntity.ok().body(orderSaved);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) String reason) {
        Order orderModified = service.updateStatus(id, status, reason);
        return ResponseEntity.ok().body(orderModified);
    }
}
