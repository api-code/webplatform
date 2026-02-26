package com.ecommerce.service;

import com.ecommerce.entity.FulfillmentEntity;
import com.ecommerce.mapper.FulfillmentMapper;
import com.ecommerce.model.Fulfillment;
import com.ecommerce.model.FulfillmentCreateRequest;
import com.ecommerce.repository.FulfillmentRepository;
import com.ecommerce.entity.OrderEntity;
import com.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FulfillmentService {

    private final FulfillmentRepository repository;
    private final OrderRepository orderRepository;
    private final FulfillmentMapper fulfillmentMapper;
    private final FulfillmentRepository fulfillmentRepository;


    public Fulfillment create(UUID orderId,
                              FulfillmentCreateRequest request) {

        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        FulfillmentEntity entity = new FulfillmentEntity();

        entity.setOrder(order);
        entity.setExternalFulfillmentId(request.getExternalFulfillmentId());

        entity.setCarrier(
                request.getCarrier() != null && request.getCarrier().isPresent()
                        ? request.getCarrier().get()
                        : null
        );

        entity.setServiceLevel(
                request.getServiceLevel() != null && request.getServiceLevel().isPresent()
                        ? request.getServiceLevel().get()
                        : null
        );

        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus().getValue());
        }

        if (request.getShippedAt() != null && request.getShippedAt().isPresent()) {
            entity.setShippedAt(request.getShippedAt().get());
        }

        if (request.getDeliveredAt() != null && request.getDeliveredAt().isPresent()) {
            entity.setDeliveredAt(request.getDeliveredAt().get());
        }

        FulfillmentEntity saved = fulfillmentRepository.save(entity);

        return fulfillmentMapper.toDto(saved);
    }

    public Fulfillment getById(UUID orderId, UUID fulfillmentId) {

        FulfillmentEntity entity = repository
                .findByIdAndOrderId(fulfillmentId, orderId)
                .orElseThrow(() -> new RuntimeException("Fulfillment not found"));

        return fulfillmentMapper.toDto(entity);
    }

    private FulfillmentEntity getEntity(UUID orderId, UUID fulfillmentId) {

        return repository
                .findByIdAndOrderId(fulfillmentId, orderId)
                .orElseThrow(() -> new RuntimeException("Fulfillment not found"));
    }

    public void delete(UUID orderId, UUID fulfillmentId) {
        FulfillmentEntity entity = getEntity(orderId, fulfillmentId);
        repository.delete(entity);
    }

    public Page<FulfillmentEntity> list(UUID orderId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("updatedAt").descending());
        return repository.findByOrderId(orderId, pageable);
    }

    public Page<FulfillmentEntity> searchByExternal(UUID orderId,
                                                    String externalId,
                                                    int page,
                                                    int size) {

        Pageable pageable = PageRequest.of(page, size);
        return repository.findByOrderIdAndExternalFulfillmentId(orderId, externalId, pageable);
    }
}