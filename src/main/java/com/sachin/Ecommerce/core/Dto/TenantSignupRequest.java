package com.sachin.Ecommerce.core.Dto;


import lombok.Data;
import org.springframework.context.annotation.Description;

@Data
public class TenantSignupRequest {

    private String tenantName;
    private String slug;

    private String ownerName;

    private String ownerEmail;

    private String ownerPassword;

}