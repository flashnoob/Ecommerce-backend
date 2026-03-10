package com.sachin.Ecommerce.core.Mapper;

import com.sachin.Ecommerce.core.Dto.TenantSignupRequest;
import com.sachin.Ecommerce.core.Entity.Tenant;
import com.sachin.Ecommerce.core.Entity.User;
import com.sachin.Ecommerce.core.Enum.UserRole;
import com.sachin.Ecommerce.core.Enum.UserStatus;

import java.time.Instant;

public class UserMapper {

    public static User toAdminUser(TenantSignupRequest request, Tenant tenant) {
        User user = new User();
        user.setName(request.getOwnerName());
        user.setEmail(request.getOwnerEmail());
        // password should be encoded before saving
        user.setPasswordHash(request.getOwnerPassword());
        user.setTenant(tenant);
        user.setRole(UserRole.TENANT_ADMIN);
        user.setCreatedAt(Instant.now());
        user.setStatus(UserStatus.INVITED);
        return user;
    }
}