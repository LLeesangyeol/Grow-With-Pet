package com.gwp.gwpbackend.Service.Auth;

import com.gwp.gwpbackend.DTO.Auth.LogoutRequestDTO;
import com.gwp.gwpbackend.DTO.Auth.LogoutResponseDTO;
import com.gwp.gwpbackend.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogoutService {

    private final UserRepository userRepository;

    public LogoutResponseDTO logout(LogoutRequestDTO dto) {
        if (!userRepository.existsById(dto.getUserId())) {
            throw new IllegalArgumentException("존재하지 않는 사용자입니다.");
        }

        // TODO: 토큰 블랙리스트 처리 또는 세션 무효화
        return new LogoutResponseDTO("로그아웃 성공했습니다.", true);
    }
}
