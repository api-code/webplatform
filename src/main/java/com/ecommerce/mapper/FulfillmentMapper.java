package com.ecommerce.mapper;

import com.ecommerce.entity.FulfillmentEntity;
import com.ecommerce.model.Fulfillment;
import com.ecommerce.model.FulfillmentStatus;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.stereotype.Component;

@Component
public class FulfillmentMapper {

    public Fulfillment toDto(FulfillmentEntity entity) {

        Fulfillment dto = new Fulfillment();

        dto.setId(entity.getId());
        dto.setOrderId(entity.getOrder().getId());
        dto.setExternalFulfillmentId(entity.getExternalFulfillmentId());
        if (entity.getCarrier() != null) {
            dto.setCarrier(JsonNullable.of(entity.getCarrier()));
        }

        if (entity.getServiceLevel() != null) {
            dto.setServiceLevel(JsonNullable.of(entity.getServiceLevel()));
        }

        if (entity.getStatus() != null)
            dto.setStatus(FulfillmentStatus.fromValue(entity.getStatus()));

        if(entity.getShippedAt() != null){
            dto.setShippedAt(JsonNullable.of(entity.getShippedAt()));
        }

        if(entity.getDeliveredAt() !=null){
            dto.setDeliveredAt(JsonNullable.of(entity.getDeliveredAt()));
        }

        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }
}