package com.ecommerce.repository;

import com.ecommerce.entity.WebsiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WebsiteRepository extends JpaRepository<WebsiteEntity, UUID> {

    List<WebsiteEntity> findByOrganizationId(UUID orgId);
}