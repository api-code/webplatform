package com.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "fulfillments",
       uniqueConstraints = @UniqueConstraint(columnNames = {"external_fulfillment_id", "order_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FulfillmentEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderEntity order;

    @Column(name = "external_fulfillment_id")
    private String externalFulfillmentId;

    private String carrier;
    private String serviceLevel;
    private String status;

    private OffsetDateTime shippedAt;
    private OffsetDateTime deliveredAt;

    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}