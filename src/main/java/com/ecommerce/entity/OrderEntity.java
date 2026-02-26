package com.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "orders",
       uniqueConstraints = @UniqueConstraint(columnNames = {"external_order_id", "org_id", "website_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "org_id", nullable = false)
    private UUID orgId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "website_id", nullable = false)
    private WebsiteEntity website;

    @Column(name = "external_order_id", nullable = false)
    private String externalOrderId;

    private String externalOrderNumber;

    private String status;
    private String financialStatus;
    private String fulfillmentStatus;

    private String customerEmail;
    private Double orderTotal;
    private String currency;

    private OffsetDateTime orderCreatedAt;
    private OffsetDateTime orderUpdatedAt;

    private OffsetDateTime ingestedAt;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}