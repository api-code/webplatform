package com.ecommerce.service;

import com.ecommerce.entity.OrganizationEntity;
import com.ecommerce.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class OrganizationService {

    private final OrganizationRepository repository;

    public OrganizationEntity create(String name, String externalId, String status) {

        OrganizationEntity entity = OrganizationEntity.builder()
                .name(name)
                .externalId(externalId)
                .status(status)
                .createdAt(OffsetDateTime.now())
                .updatedAt(OffsetDateTime.now())
                .build();

        return repository.save(entity);
    }

    public OrganizationEntity getById(java.util.UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found"));
    }
}