package com.dev.mosquera.ordersservice.repository;

import com.dev.mosquera.ordersservice.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
