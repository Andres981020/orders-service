package com.dev.mosquera.ordersservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Column(nullable = false, length = 100)
    private String customerId;
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal total;
    @Column(nullable = false)
    private LocalDateTime createdAt;
    private LocalDateTime processedAt;
    @Column(length = 255)
    private String rejectionReason;
}
