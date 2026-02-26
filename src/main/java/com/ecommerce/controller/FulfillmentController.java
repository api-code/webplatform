package com.ecommerce.controller;

import com.ecommerce.api.OrdersApi;

import com.ecommerce.model.Fulfillment;
import com.ecommerce.model.FulfillmentCreateRequest;
import com.ecommerce.service.FulfillmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class FulfillmentController implements OrdersApi {

    private final FulfillmentService fulfillmentService;

    @Override
    public ResponseEntity<Fulfillment> createFulfillment(
            UUID orderId,
            FulfillmentCreateRequest request) {

        Fulfillment response =
                fulfillmentService.create(orderId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Override
    public ResponseEntity<Fulfillment> getFulfillmentById(
            UUID orderId,
            UUID fulfillmentId) {

        Fulfillment response =
                fulfillmentService.getById(orderId, fulfillmentId);

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Void> deleteFulfillment(
            UUID orderId,
            UUID fulfillmentId) {

        fulfillmentService.delete(orderId, fulfillmentId);

        return ResponseEntity.noContent().build();
    }

}