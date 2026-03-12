package com.gwp.growwithpetbackend.repository;

import com.gwp.growwithpetbackend.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, String> {

    boolean existsById(String id);

}