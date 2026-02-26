package com.ecommerce.repository;

import com.ecommerce.entity.TrackingEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TrackingRepository extends JpaRepository<TrackingEntity, UUID> {

    Optional<TrackingEntity> findByIdAndFulfillmentId(UUID id, UUID fulfillmentId);

    Page<TrackingEntity> findByFulfillmentId(UUID fulfillmentId, Pageable pageable);

    Page<TrackingEntity> findByFulfillmentIdAndTrackingNumber(
            UUID fulfillmentId,
            String trackingNumber,
            Pageable pageable
    );
}