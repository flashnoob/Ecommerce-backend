package com.sachin.Ecommerce.core.Repository;

import com.sachin.Ecommerce.core.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository  extends JpaRepository<User, UUID>{

}

