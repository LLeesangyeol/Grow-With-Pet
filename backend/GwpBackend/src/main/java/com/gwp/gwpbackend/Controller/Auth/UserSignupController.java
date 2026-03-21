package com.gwp.gwpbackend.Controller.Auth;

import com.gwp.gwpbackend.DTO.Auth.*;
import com.gwp.gwpbackend.DTO.Common.ApiResponseDTO;
import com.gwp.gwpbackend.Service.Auth.LoginService;
import com.gwp.gwpbackend.Service.User.UserManagementService;
import com.gwp.gwpbackend.Service.Auth.UserSignupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserSignupController {

    private final UserSignupService userSignupService;
    private final LoginService loginService;
    private final UserManagementService userManagementService;

    @PostMapping("/users")
    public ResponseEntity<SignupResponseDTO> signup(@RequestBody SignupRequestDTO dto) {
        try {
            SignupResponseDTO response = userSignupService.signup(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto) {
        try {
            LoginResponseDTO response = loginService.login(dto);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<LogoutResponseDTO> logout(@RequestBody LogoutRequestDTO dto) {
        try {
            LogoutResponseDTO response = userManagementService.logout(dto);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
