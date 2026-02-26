package com.ecommerce.controller;

import com.ecommerce.api.OrdersApi;
import com.ecommerce.entity.OrderEntity;
import com.ecommerce.mapper.OrderMapper;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderCreateRequest;
import com.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class OrderController implements OrdersApi {

    private final OrderService service;
    private final OrderMapper mapper;

    @Override
    public ResponseEntity<Order> createOrder(OrderCreateRequest request) {

        OrderEntity entity = service.createOrUpsert(
                request.getOrgId(),
                request.getWebsiteId(),
                request.getExternalOrderId(),
                request.getExternalOrderNumber() != null && request.getExternalOrderNumber().isPresent()
                        ? request.getExternalOrderNumber().get()
                        : null,
                request.getStatus() != null ? request.getStatus().getValue() : null,
                request.getFinancialStatus() != null ? request.getFinancialStatus().getValue() : null,
                request.getFulfillmentStatus() != null ? request.getFulfillmentStatus().getValue() : null,
                request.getCustomerEmail() != null && request.getCustomerEmail().isPresent()
                        ? request.getCustomerEmail().get()
                        : null,
                request.getOrderTotal(),
                request.getCurrency() != null && request.getCurrency().isPresent()
                        ? request.getCurrency().get()
                        : null,
                request.getOrderCreatedAt() != null && request.getOrderCreatedAt().isPresent()
                        ? request.getOrderCreatedAt().get()
                        : OffsetDateTime.now(),
                request.getOrderUpdatedAt() != null && request.getOrderUpdatedAt().isPresent()
                        ? request.getOrderUpdatedAt().get()
                        : OffsetDateTime.now()
        );

        return ResponseEntity.status(201).body(mapper.toDto(entity));
    }

    @Override
    public ResponseEntity<Order> getOrderById(UUID orderId) {
        return ResponseEntity.ok(mapper.toDto(service.getById(orderId)));
    }

    @Override
    public ResponseEntity<Void> deleteOrder(UUID orderId) {
        service.delete(orderId);
        return ResponseEntity.noContent().build();
    }
}