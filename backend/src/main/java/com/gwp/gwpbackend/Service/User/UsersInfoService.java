package com.gwp.gwpbackend.Service.User;

import com.gwp.gwpbackend.DTO.User.UserInfoResponseDTO;
import com.gwp.gwpbackend.Entity.UserEntity;
import com.gwp.gwpbackend.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsersInfoService {

    private final UserRepository userRepository;

    public UserInfoResponseDTO getUserById(String userId) {
        Optional<UserEntity> user = userRepository.findById(userId);
        return user.map(this::convertToDTO).orElse(null);
    }

    private UserInfoResponseDTO convertToDTO(UserEntity entity) {
        return new UserInfoResponseDTO(entity.getUserId(), entity.getEmail(), entity.getNickname());
    }
}
