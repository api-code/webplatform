package com.ecommerce.repository;

import com.ecommerce.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<OrderEntity, UUID> {

    Optional<OrderEntity> findByExternalOrderIdAndOrgIdAndWebsiteId(
            String externalOrderId,
            UUID orgId,
            UUID websiteId
    );
}