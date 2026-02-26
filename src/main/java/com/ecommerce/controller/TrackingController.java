package com.ecommerce.controller;

import com.ecommerce.api.FulfillmentsApi;
import com.ecommerce.model.PagedTracking;
import com.ecommerce.model.Tracking;
import com.ecommerce.model.TrackingCreateRequest;
import com.ecommerce.model.TrackingStatus;
import com.ecommerce.service.TrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class TrackingController implements FulfillmentsApi {

    private final TrackingService service;

    @Override
    public ResponseEntity<Tracking> createTracking(
            UUID fulfillmentId,
            TrackingCreateRequest request) {

        Tracking response = service.create(fulfillmentId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Override
    public ResponseEntity<Tracking> getTrackingById(
            UUID fulfillmentId,
            UUID trackingId) {

        return ResponseEntity.ok(
                service.getById(fulfillmentId, trackingId)
        );
    }

    @Override
    public ResponseEntity<Void> deleteTracking(
            UUID fulfillmentId,
            UUID trackingId) {

        service.delete(fulfillmentId, trackingId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<PagedTracking> listTracking(
            UUID fulfillmentId,
            java.time.OffsetDateTime from,
            java.time.OffsetDateTime to,
            Integer page,
            Integer size,
            String sort,
            TrackingStatus status,
            String carrier,
            String trackingNumber) {

        return ResponseEntity.ok(
                service.list(fulfillmentId, page, size)
        );
    }
}