package com.ecommerce.repository;

import com.ecommerce.entity.FulfillmentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FulfillmentRepository extends JpaRepository<FulfillmentEntity, UUID> {

    Page<FulfillmentEntity> findByOrderId(UUID orderId, Pageable pageable);

    Optional<FulfillmentEntity> findByIdAndOrderId(UUID id, UUID orderId);

    Page<FulfillmentEntity> findByOrderIdAndExternalFulfillmentId(
            UUID orderId,
            String externalFulfillmentId,
            Pageable pageable
    );
}