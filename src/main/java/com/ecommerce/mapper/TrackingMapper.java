package com.ecommerce.mapper;

import com.ecommerce.entity.TrackingEntity;
import com.ecommerce.model.Tracking;
import com.ecommerce.model.TrackingStatus;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.stereotype.Component;

@Component
public class TrackingMapper {

    public Tracking toDto(TrackingEntity entity) {

        Tracking dto = new Tracking();

        dto.setId(entity.getId());
        dto.setFulfillmentId(entity.getFulfillment().getId());
        dto.setTrackingNumber(entity.getTrackingNumber());
        if(entity.getCarrier() != null){
            dto.setCarrier(JsonNullable.of(entity.getCarrier()));
        }

        if(entity.getTrackingUrl() != null){
            dto.setTrackingUrl(JsonNullable.of(entity.getTrackingUrl()));
        }


        if (entity.getStatus() != null)
            dto.setStatus(TrackingStatus.fromValue(entity.getStatus()));

        dto.setIsPrimary(entity.getIsPrimary());
        if(entity.getLastEventAt() !=null){
            dto.setLastEventAt(JsonNullable.of(entity.getLastEventAt()));
        }

        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }
}