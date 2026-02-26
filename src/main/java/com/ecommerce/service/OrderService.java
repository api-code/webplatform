package com.ecommerce.service;

import com.ecommerce.entity.OrderEntity;
import com.ecommerce.entity.WebsiteEntity;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.WebsiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final WebsiteRepository websiteRepository;

    public OrderEntity createOrUpsert(UUID orgId,
                                      UUID websiteId,
                                      String externalOrderId,
                                      String externalOrderNumber,
                                      String status,
                                      String financialStatus,
                                      String fulfillmentStatus,
                                      String customerEmail,
                                      Double orderTotal,
                                      String currency,
                                      OffsetDateTime orderCreatedAt,
                                      OffsetDateTime orderUpdatedAt) {

        WebsiteEntity website = websiteRepository.findById(websiteId)
                .orElseThrow(() -> new RuntimeException("Website not found"));

        if (!website.getOrganization().getId().equals(orgId)) {
            throw new RuntimeException("Website does not belong to organization");
        }

        return orderRepository
                .findByExternalOrderIdAndOrgIdAndWebsiteId(
                        externalOrderId, orgId, websiteId)
                .map(existing -> {
                    existing.setStatus(status);
                    existing.setFinancialStatus(financialStatus);
                    existing.setFulfillmentStatus(fulfillmentStatus);
                    existing.setCustomerEmail(customerEmail);
                    existing.setOrderTotal(orderTotal);
                    existing.setCurrency(currency);
                    existing.setOrderUpdatedAt(orderUpdatedAt);
                    existing.setUpdatedAt(OffsetDateTime.now());
                    return orderRepository.save(existing);
                })
                .orElseGet(() -> {

                    OrderEntity entity = OrderEntity.builder()
                            .orgId(orgId)
                            .website(website)
                            .externalOrderId(externalOrderId)
                            .externalOrderNumber(externalOrderNumber)
                            .status(status)
                            .financialStatus(financialStatus)
                            .fulfillmentStatus(fulfillmentStatus)
                            .customerEmail(customerEmail)
                            .orderTotal(orderTotal)
                            .currency(currency)
                            .orderCreatedAt(orderCreatedAt)
                            .orderUpdatedAt(orderUpdatedAt)
                            .ingestedAt(OffsetDateTime.now())
                            .createdAt(OffsetDateTime.now())
                            .updatedAt(OffsetDateTime.now())
                            .build();

                    return orderRepository.save(entity);
                });
    }

    public OrderEntity getById(UUID orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public void delete(UUID orderId) {
        orderRepository.deleteById(orderId);
    }
}