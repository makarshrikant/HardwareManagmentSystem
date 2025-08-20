package com.rt.repostory;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rt.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

	UserEntity findByEmailAndPasswordAndRole(String email, String password, String role);
    
}
