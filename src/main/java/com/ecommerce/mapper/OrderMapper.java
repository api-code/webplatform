package com.ecommerce.mapper;

import com.ecommerce.entity.OrderEntity;
import com.ecommerce.model.*;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public Order toDto(OrderEntity entity) {

        Order dto = new Order();

        dto.setId(entity.getId());
        dto.setOrgId(entity.getOrgId());
        dto.setWebsiteId(entity.getWebsite().getId());
        dto.setExternalOrderId(entity.getExternalOrderId());

        if (entity.getExternalOrderNumber() != null)
            dto.setExternalOrderNumber(JsonNullable.of(entity.getExternalOrderNumber()));

        if (entity.getStatus() != null)
            dto.setStatus(OrderStatus.fromValue(entity.getStatus()));

        if (entity.getFinancialStatus() != null)
            dto.setFinancialStatus(FinancialStatus.fromValue(entity.getFinancialStatus()));

        if (entity.getFulfillmentStatus() != null)
            dto.setFulfillmentStatus(FulfillmentOverallStatus.fromValue(entity.getFulfillmentStatus()));

        if (entity.getCustomerEmail() != null)
            dto.setCustomerEmail(JsonNullable.of(entity.getCustomerEmail()));

        dto.setOrderTotal(entity.getOrderTotal());

        if (entity.getCurrency() != null)
            dto.setCurrency(JsonNullable.of(entity.getCurrency()));

        dto.setOrderCreatedAt(JsonNullable.of(entity.getOrderCreatedAt()));
        dto.setOrderUpdatedAt(JsonNullable.of(entity.getOrderUpdatedAt()));

        dto.setIngestedAt(entity.getIngestedAt());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }
}