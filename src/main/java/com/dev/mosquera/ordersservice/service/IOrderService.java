package com.dev.mosquera.ordersservice.service;

import com.dev.mosquera.ordersservice.domain.Order;
import com.dev.mosquera.ordersservice.dto.CreateOrderRequest;

public interface IOrderService {
    public Order createOrder(CreateOrderRequest orderToSave);
    public Order updateStatus(Long id, String status, String reason);
}
