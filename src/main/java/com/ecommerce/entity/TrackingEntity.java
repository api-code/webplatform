package com.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "tracking",
       uniqueConstraints = @UniqueConstraint(columnNames = {"tracking_number", "fulfillment_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fulfillment_id", nullable = false)
    private FulfillmentEntity fulfillment;

    @Column(name = "tracking_number", nullable = false)
    private String trackingNumber;

    private String carrier;
    private String trackingUrl;
    private String status;

    private Boolean isPrimary;

    private OffsetDateTime lastEventAt;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}