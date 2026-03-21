package com.gwp.gwpbackend.Service.Auth;

import com.gwp.gwpbackend.DTO.Auth.SignupRequestDTO;
import com.gwp.gwpbackend.DTO.Auth.SignupResponseDTO;
import com.gwp.gwpbackend.Entity.UserEntity;
import com.gwp.gwpbackend.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserSignupService {

    private final UserRepository userRepository;

    public SignupResponseDTO signup(SignupRequestDTO dto) {
        if (userRepository.existsById(dto.getUserId())) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }
        
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }
        
        if (userRepository.existsByNickname(dto.getNickname())) {
            throw new IllegalArgumentException("이미 사용 중인 닉네임입니다.");
        }

        UserEntity user = UserEntity.builder()
                .userId(dto.getUserId())
                .email(dto.getEmail())
                .userPassword(dto.getUserPassword())
                .nickname(dto.getNickname())
                .build();

        UserEntity savedUser = userRepository.save(user);
        
        return new SignupResponseDTO(savedUser.getUserId(), savedUser.getEmail(), savedUser.getNickname());
    }
}
