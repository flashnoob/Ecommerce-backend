package com.sachin.Ecommerce.core.Dto;

import lombok.*;

import java.time.Instant;
import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TenantResponse {
    private UUID tenantId;
    private String ownerName;
    private String ownerEmail;
    private String plan;
    private String accessToken;
    private String tokenType;
    private Instant createdAt;
}