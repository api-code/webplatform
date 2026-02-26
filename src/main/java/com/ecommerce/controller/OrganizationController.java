package com.ecommerce.controller;

import com.ecommerce.api.OrganizationsApi;
import com.ecommerce.entity.OrganizationEntity;
import com.ecommerce.mapper.OrganizationMapper;
import com.ecommerce.model.Organization;
import com.ecommerce.model.OrganizationCreateRequest;
import com.ecommerce.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class OrganizationController implements OrganizationsApi {

    private final OrganizationService service;
    private final OrganizationMapper mapper;

    @Override
    public ResponseEntity<Organization> createOrganization(OrganizationCreateRequest request) {

        String externalId = null;

        JsonNullable<String> ext = request.getExternalId();
        if (ext != null && ext.isPresent()) {
            externalId = ext.get();
        }

        OrganizationEntity entity = service.create(
                request.getName(),
                externalId,
                request.getStatus() != null
                        ? request.getStatus().getValue()
                        : "ACTIVE"
        );

        return ResponseEntity.status(201)
                .body(mapper.toDto(entity));
    }

    @Override
    public ResponseEntity<Organization> getOrganizationById(UUID id) {

        OrganizationEntity entity = service.getById(id);

        return ResponseEntity.ok(
                mapper.toDto(entity)
        );
    }
}