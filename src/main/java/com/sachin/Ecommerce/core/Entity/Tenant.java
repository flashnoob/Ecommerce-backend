package com.sachin.Ecommerce.core.Entity;

import com.sachin.Ecommerce.core.Enum.TenantPlan;
import com.sachin.Ecommerce.core.Enum.TenantStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tenants")
@Getter
@Setter
@NoArgsConstructor
public class Tenant extends BaseEntity {
    private String name;

    @Column(nullable = false, unique = true)
    private String slug;

    @Enumerated(EnumType.STRING)
    private TenantPlan plan;
    @Enumerated(EnumType.STRING)
    private TenantStatus status;

}