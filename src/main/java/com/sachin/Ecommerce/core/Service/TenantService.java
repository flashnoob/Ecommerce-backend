package com.sachin.Ecommerce.core.Service;

import com.sachin.Ecommerce.core.Dto.TenantResponse;
import com.sachin.Ecommerce.core.Dto.TenantSignupRequest;
import com.sachin.Ecommerce.core.Entity.Tenant;
import com.sachin.Ecommerce.core.Entity.User;
import com.sachin.Ecommerce.core.Mapper.TenantMapper;
import com.sachin.Ecommerce.core.Mapper.UserMapper;
import com.sachin.Ecommerce.core.Repository.TenantRepository;
import com.sachin.Ecommerce.core.Repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TenantService {

final TenantRepository tenantRepository;
    final UserRepository userRepository;
    final UserService userService;


TenantService(TenantRepository tenantRepository,
              UserRepository userRepository, UserService userService){

    this.tenantRepository=tenantRepository;
    this.userRepository=userRepository;

    this.userService = userService;
}
@Transactional
public TenantResponse signup(TenantSignupRequest tenantSignupRequest){
    Tenant tenant = TenantMapper.toEntity(tenantSignupRequest);
    tenant= tenantRepository.save(tenant);
    User admin=userService.saveAdminUser(tenantSignupRequest,tenant);
    return TenantMapper.toSignupResponse(tenant, admin);
}



}
