package com.dev.mosquera.ordersservice.service;

import com.dev.mosquera.ordersservice.domain.Order;

public interface IOrderService {
    public Order createOrder(Order orderToSave);
    public Order updateStatus(Long id, String status, String reason);
}
