package com.gwp.gwpbackend;

import com.gwp.gwpbackend.DTO.SignupRequestDTO;
import com.gwp.gwpbackend.Entity.UserEntity;
import com.gwp.gwpbackend.Repository.UserRepository;
import com.gwp.gwpbackend.Service.UserService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class UserServiceIntegrationTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Test
    void signupSavesUserToDatabase() {
        String suffix = String.valueOf(System.nanoTime() % 10000);

        SignupRequestDTO dto = new SignupRequestDTO();
        dto.setUserId("user" + suffix);
        dto.setEmail("u" + suffix + "@test.com");
        dto.setUserPassword("password123");
        dto.setNickname("nick" + suffix);

        userService.signup(dto);

        UserEntity savedUser = userRepository.findById(dto.getUserId()).orElse(null);

        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getEmail()).isEqualTo(dto.getEmail());
        assertThat(savedUser.getNickname()).isEqualTo(dto.getNickname());
    }

    @Test
    void signupThrowsExceptionWhenUserIdExists() {
        String suffix = String.valueOf(System.nanoTime() % 10000);
        String duplicateUserId = "dupusr" + suffix;

        // 첫 번째 사용자 등록
        SignupRequestDTO firstDto = new SignupRequestDTO();
        firstDto.setUserId(duplicateUserId);
        firstDto.setEmail("f" + suffix + "@t.com");
        firstDto.setUserPassword("password123");
        firstDto.setNickname("nick1" + suffix);
        userService.signup(firstDto);

        // 같은 userId로 가입 시도
        SignupRequestDTO secondDto = new SignupRequestDTO();
        secondDto.setUserId(duplicateUserId);
        secondDto.setEmail("s" + suffix + "@t.com");
        secondDto.setUserPassword("password123");
        secondDto.setNickname("nick2" + suffix);

        assertThatThrownBy(() -> userService.signup(secondDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("User ID already exists.");
    }

    @Test
    void signupThrowsExceptionWhenEmailExists() {
        String suffix = String.valueOf(System.nanoTime() % 10000);
        String duplicateEmail = "e" + suffix + "@t.com";

        // 첫 번째 사용자 등록
        SignupRequestDTO firstDto = new SignupRequestDTO();
        firstDto.setUserId("usr1" + suffix);
        firstDto.setEmail(duplicateEmail);
        firstDto.setUserPassword("password123");
        firstDto.setNickname("nk1" + suffix);
        userService.signup(firstDto);

        // 같은 email로 가입 시도
        SignupRequestDTO secondDto = new SignupRequestDTO();
        secondDto.setUserId("usr2" + suffix);
        secondDto.setEmail(duplicateEmail);
        secondDto.setUserPassword("password123");
        secondDto.setNickname("nk2" + suffix);

        assertThatThrownBy(() -> userService.signup(secondDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Email already exists.");
    }

    @Test
    void signupThrowsExceptionWhenNicknameExists() {
        String suffix = String.valueOf(System.nanoTime() % 10000);
        String duplicateNickname = "nek" + suffix;

        // 첫 번째 사용자 등록
        SignupRequestDTO firstDto = new SignupRequestDTO();
        firstDto.setUserId("ua" + suffix);
        firstDto.setEmail("ea" + suffix + "@t.com");
        firstDto.setUserPassword("password123");
        firstDto.setNickname(duplicateNickname);
        userService.signup(firstDto);

        // 같은 nickname으로 가입 시도
        SignupRequestDTO secondDto = new SignupRequestDTO();
        secondDto.setUserId("ub" + suffix);
        secondDto.setEmail("eb" + suffix + "@t.com");
        secondDto.setUserPassword("password123");
        secondDto.setNickname(duplicateNickname);

        assertThatThrownBy(() -> userService.signup(secondDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Nickname already exists.");
    }
}
