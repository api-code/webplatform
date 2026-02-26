package com.ecommerce.mapper;

import com.ecommerce.entity.OrganizationEntity;
import com.ecommerce.model.OrgStatus;
import com.ecommerce.model.Organization;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.stereotype.Component;

@Component
public class OrganizationMapper {

    public Organization toDto(OrganizationEntity entity) {

        Organization dto = new Organization();

        dto.setId(entity.getId());
        dto.setName(entity.getName());

        if (entity.getExternalId() != null) {
            dto.setExternalId(JsonNullable.of(entity.getExternalId()));
        }

        OrgStatus.fromValue(entity.getStatus());
        dto.setStatus(
                OrgStatus.fromValue(entity.getStatus())
        );
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }
}