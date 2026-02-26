package com.ecommerce.service;

import com.ecommerce.entity.FulfillmentEntity;
import com.ecommerce.entity.TrackingEntity;
import com.ecommerce.mapper.TrackingMapper;
import com.ecommerce.model.PagedTracking;
import com.ecommerce.model.Tracking;
import com.ecommerce.model.TrackingCreateRequest;
import com.ecommerce.repository.FulfillmentRepository;
import com.ecommerce.repository.TrackingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TrackingService {

    private final TrackingRepository repository;
    private final FulfillmentRepository fulfillmentRepository;
    private final TrackingMapper mapper;

    public Tracking create(UUID fulfillmentId,
                           TrackingCreateRequest request) {

        FulfillmentEntity fulfillment =
                fulfillmentRepository.findById(fulfillmentId)
                        .orElseThrow(() -> new RuntimeException("Fulfillment not found"));

        TrackingEntity entity = new TrackingEntity();

        entity.setFulfillment(fulfillment);
        entity.setTrackingNumber(request.getTrackingNumber());
        entity.setCarrier(request.getCarrier().orElse(null));
        entity.setTrackingUrl(request.getTrackingUrl().orElse(null));
        entity.setIsPrimary(request.getIsPrimary());

        if (request.getLastEventAt().isPresent()) {
            entity.setLastEventAt(request.getLastEventAt().get());
        }

        TrackingEntity saved = repository.save(entity);

        return mapper.toDto(saved);
    }

    public Tracking getById(UUID fulfillmentId, UUID trackingId) {

        TrackingEntity entity = repository.findById(trackingId)
                .orElseThrow(() -> new RuntimeException("Tracking not found"));

        return mapper.toDto(entity);
    }

    public void delete(UUID fulfillmentId, UUID trackingId) {

        TrackingEntity entity = repository.findById(trackingId)
                .orElseThrow(() -> new RuntimeException("Tracking not found"));

        repository.delete(entity);
    }

    public PagedTracking list(UUID fulfillmentId,
                              Integer page,
                              Integer size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<TrackingEntity> result =
                repository.findByFulfillmentId(fulfillmentId, pageable);

        List<Tracking> data = result.getContent()
                .stream()
                .map(mapper::toDto)
                .toList();

        PagedTracking response = new PagedTracking();
        response.setData(data);
        response.setPage(result.getNumber());
        response.setSize(result.getSize());
        response.setTotalElements((int) result.getTotalElements());
        response.setTotalPages(result.getTotalPages());
        response.setHasNext(result.hasNext());

        return response;
    }
}