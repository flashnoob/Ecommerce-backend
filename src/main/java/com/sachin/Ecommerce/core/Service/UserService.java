package com.sachin.Ecommerce.core.Service;

import com.sachin.Ecommerce.core.Dto.TenantSignupRequest;
import com.sachin.Ecommerce.core.Entity.Tenant;
import com.sachin.Ecommerce.core.Entity.User;
import com.sachin.Ecommerce.core.Mapper.UserMapper;
import com.sachin.Ecommerce.core.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User saveAdminUser(TenantSignupRequest tenantSignupRequest,Tenant tenant){
        User admin=UserMapper.toAdminUser(tenantSignupRequest,tenant);
        return userRepository.save(admin);
    }
}
