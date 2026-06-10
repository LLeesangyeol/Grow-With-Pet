package com.gwp.gwpbackend.Service.User;

import com.gwp.gwpbackend.DTO.Auth.LogoutRequestDTO;
import com.gwp.gwpbackend.DTO.Auth.LogoutResponseDTO;
import com.gwp.gwpbackend.DTO.User.PasswordChangeRequestDTO;
import com.gwp.gwpbackend.DTO.User.UserUpdateRequestDTO;
import com.gwp.gwpbackend.DTO.User.UserUpdateResponseDTO;
import com.gwp.gwpbackend.Entity.UserEntity;
import com.gwp.gwpbackend.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserManagementService {

    private final UserRepository userRepository;

    public UserUpdateResponseDTO updateUser(String userId, UserUpdateRequestDTO dto) {
        Optional<UserEntity> userOpt = userRepository.findById(userId);
        
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("존재하지 않는 사용자입니다.");
        }

        UserEntity user = userOpt.get();

        if (!user.getEmail().equals(dto.getEmail()) && userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }

        if (!user.getNickname().equals(dto.getNickname()) && userRepository.existsByNickname(dto.getNickname())) {
            throw new IllegalArgumentException("이미 사용 중인 닉네임입니다.");
        }

        user.setEmail(dto.getEmail());
        user.setNickname(dto.getNickname());
        UserEntity updatedUser = userRepository.save(user);

        return new UserUpdateResponseDTO(updatedUser.getUserId(), updatedUser.getEmail(), updatedUser.getNickname(), "사용자 정보가 수정되었습니다.");
    }

    public void deleteUser(String userId) {
        if (!userRepository.existsById(userId)) {
            throw new IllegalArgumentException("존재하지 않는 사용자입니다.");
        }

        userRepository.deleteById(userId);
    }

    public void changePassword(String userId, PasswordChangeRequestDTO dto) {
        Optional<UserEntity> userOpt = userRepository.findById(userId);
        
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("존재하지 않는 사용자입니다.");
        }

        UserEntity user = userOpt.get();

        if (!user.getUserPassword().equals(dto.getOldPassword())) {
            throw new IllegalArgumentException("기존 비밀번호가 일치하지 않습니다.");
        }

        user.setUserPassword(dto.getNewPassword());
        userRepository.save(user);
    }

    public LogoutResponseDTO logout(LogoutRequestDTO dto) {
        if (!userRepository.existsById(dto.getUserId())) {
            throw new IllegalArgumentException("존재하지 않는 사용자입니다.");
        }

        return new LogoutResponseDTO("로그아웃 성공했습니다.", true);
    }
}
