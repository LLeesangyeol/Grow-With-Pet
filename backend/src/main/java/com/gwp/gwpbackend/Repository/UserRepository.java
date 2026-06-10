package com.gwp.gwpbackend.Repository;

import com.gwp.gwpbackend.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, String> {

    boolean existsByEmail(String email);
    boolean existsByNickname(String nickname);

    @Override
    boolean existsById(String s);

}