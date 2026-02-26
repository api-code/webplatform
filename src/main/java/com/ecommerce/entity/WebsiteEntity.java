package com.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "websites")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WebsiteEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "org_id", nullable = false)
    private OrganizationEntity organization;

    @Column(nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    private String platform;
    private String domain;
    private String status;

    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}