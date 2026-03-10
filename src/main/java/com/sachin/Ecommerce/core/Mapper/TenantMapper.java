package com.sachin.Ecommerce.core.Mapper;

import com.sachin.Ecommerce.core.Dto.TenantResponse;
import com.sachin.Ecommerce.core.Dto.TenantSignupRequest;
import com.sachin.Ecommerce.core.Entity.Tenant;
import com.sachin.Ecommerce.core.Entity.User;
import com.sachin.Ecommerce.core.Enum.TenantPlan;

import java.time.Instant;
import java.util.UUID;

public class TenantMapper {

    public static Tenant toEntity(TenantSignupRequest request) {
        Tenant tenant = new Tenant();
        tenant.setName(request.getTenantName());
        tenant.setPlan(TenantPlan.FREE);
        tenant.setCreatedAt(Instant.now());
        tenant.setSlug(request.getSlug());
        return tenant;
    }


    public static TenantResponse toResponse(Tenant tenant, String accessToken) {

        TenantResponse response = new TenantResponse();
        response.setTenantId(tenant.getId());
        response.setOwnerName(tenant.getName());
        response.setPlan(tenant.getPlan().name());
        response.setAccessToken(accessToken);
        response.setTokenType("Bearer");
        response.setCreatedAt(tenant.getCreatedAt());
        return response;
    }
    public static TenantResponse toSignupResponse(Tenant tenant, User admin) {

        TenantResponse response = new TenantResponse();

        response.setTenantId(tenant.getId());
        response.setOwnerName(tenant.getName());
        response.setPlan(tenant.getPlan().name());
        response.setOwnerEmail(admin.getEmail());
        response.setCreatedAt(tenant.getCreatedAt());
        return response;
    }
}