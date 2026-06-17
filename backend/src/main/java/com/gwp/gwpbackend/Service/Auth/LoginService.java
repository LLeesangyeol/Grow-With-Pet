package com.gwp.gwpbackend.Service.Auth;

import com.gwp.gwpbackend.DTO.Auth.LoginRequestDTO;
import com.gwp.gwpbackend.DTO.Auth.LoginResponseDTO;
import com.gwp.gwpbackend.Entity.UserEntity;
import com.gwp.gwpbackend.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepository userRepository;

    public LoginResponseDTO login(LoginRequestDTO dto) {
        Optional<UserEntity> user = userRepository.findById(dto.getUserId());
        
        if (user.isEmpty()) {
            throw new IllegalArgumentException("존재하지 않는 사용자입니다.");
        }

        UserEntity userEntity = user.get();
        
        if (!userEntity.getUserPassword().equals(dto.getUserPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        return new LoginResponseDTO(
            userEntity.getUserId(),
            userEntity.getEmail(),
            userEntity.getNickname(),
            null // TODO: JWT 토큰 생성
        );
    }
}
