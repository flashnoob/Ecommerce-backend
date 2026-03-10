package com.sachin.Ecommerce.core.Controller;

import com.sachin.Ecommerce.core.Dto.TenantResponse;
import com.sachin.Ecommerce.core.Dto.TenantSignupRequest;
import com.sachin.Ecommerce.core.Entity.Tenant;
import com.sachin.Ecommerce.core.Repository.TenantRepository;
import com.sachin.Ecommerce.core.Service.TenantService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tenants")
public class TenantController {
final TenantService tenantService;
    TenantController(TenantService tenantService){
        this.tenantService=tenantService;
    }
    @GetMapping
    public List<Tenant> getAll() {
        return List.of();
    }

    @PostMapping()
    public TenantResponse saveTenant(@RequestBody TenantSignupRequest tenantSignupRequest) {
    return  tenantService.signup(tenantSignupRequest);
    }
}