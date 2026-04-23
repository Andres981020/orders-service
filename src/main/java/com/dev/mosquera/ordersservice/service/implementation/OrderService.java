package com.dev.mosquera.ordersservice.service.implementation;

import com.dev.mosquera.ordersservice.domain.Order;
import com.dev.mosquera.ordersservice.domain.OrderStatus;
import com.dev.mosquera.ordersservice.dto.CreateOrderRequest;
import com.dev.mosquera.ordersservice.repository.OrderRepository;
import com.dev.mosquera.ordersservice.service.IOrderService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

@Service
public class OrderService implements IOrderService {
    private final OrderRepository repository;
    private final SqsClient sqsClient;
    private final ObjectMapper objectMapper;

    @Value("${aws.sqs.queue-url}")
    private String queueUrl;

    public OrderService(OrderRepository repository, SqsClient sqsClient, ObjectMapper objectMapper) {
        this.repository = repository;
        this.sqsClient = sqsClient;
        this.objectMapper = objectMapper;
    }

    @Override
    public Order createOrder(CreateOrderRequest request) {
        Order orderToSave = Order.builder()
                .customerId(request.getCustomerId())
                .total(request.getTotal())
                .status(OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .build();

        Order orderSaved = repository.save(orderToSave);

        publishEvent(orderSaved);

        return orderSaved;
    }

    @Override
    public Order updateStatus(Long id, String status, String reason) {
        Order orderFound = repository.findById(id)
                .orElseThrow();

        orderFound.setStatus(OrderStatus.valueOf(status));
        orderFound.setProcessedAt(LocalDateTime.now());

        if(reason != null) {
            orderFound.setRejectionReason(reason);
        }
        return repository.save(orderFound);
    }

    private void publishEvent(Order orderSaved) {
        try {
            String message = objectMapper.writeValueAsString(orderSaved);

            sqsClient.sendMessage(SendMessageRequest.builder()
                    .queueUrl(queueUrl)
                    .messageBody(message)
                    .build());
        } catch (Exception e) {
            throw new RuntimeException("Error publicando evento SQS", e);
        }
    }
}
