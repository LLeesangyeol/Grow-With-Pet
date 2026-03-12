package com.gwp.growwithpetbackend.service;

import com.gwp.growwithpetbackend.dto.SignupDTO;
import com.gwp.growwithpetbackend.entity.UserEntity;
import com.gwp.growwithpetbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public void signup(SignupDTO request) {

        if(userRepository.existsById(request.getUserId())){
            throw new RuntimeException("이미 존재하는 아이디입니다.");
        }

        UserEntity user = UserEntity.builder()
                .userId(request.getUserId())
                .email(request.getEmail())
                .password(request.getPassword())
                .nickname(request.getNickname())
                .build();

        userRepository.save(user);
    }
}