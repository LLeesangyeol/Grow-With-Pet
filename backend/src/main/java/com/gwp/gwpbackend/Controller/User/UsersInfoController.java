package com.gwp.gwpbackend.Controller.User;

import com.gwp.gwpbackend.DTO.User.*;
import com.gwp.gwpbackend.DTO.Common.ApiResponseDTO;
import com.gwp.gwpbackend.Service.User.UsersInfoService;
import com.gwp.gwpbackend.Service.User.UserManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/info")
@RequiredArgsConstructor
public class UsersInfoController {

    private final UsersInfoService usersInfoService;
    private final UserManagementService userManagementService;

    @GetMapping("/users/{user_id}")
    public ResponseEntity<UserInfoResponseDTO> getUserById(@PathVariable String user_id) {
        try {
            UserInfoResponseDTO user = usersInfoService.getUserById(user_id);
            if (user != null) {
                return ResponseEntity.ok(user);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/users/{user_id}")
    public ResponseEntity<UserUpdateResponseDTO> updateUser(@PathVariable String user_id, @RequestBody UserUpdateRequestDTO dto) {
        try {
            UserUpdateResponseDTO response = userManagementService.updateUser(user_id, dto);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/users/{user_id}")
    public ResponseEntity<ApiResponseDTO> deleteUser(@PathVariable String user_id) {
        try {
            userManagementService.deleteUser(user_id);
            return ResponseEntity.ok(new ApiResponseDTO("회원 탈퇴가 완료되었습니다.", true, 200));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponseDTO(e.getMessage(), false, 404));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponseDTO("탈퇴 처리에 실패했습니다.", false, 500));
        }
    }

    @PatchMapping("/users/{user_id}/password")
    public ResponseEntity<ApiResponseDTO> changePassword(@PathVariable String user_id, @RequestBody PasswordChangeRequestDTO dto) {
        try {
            userManagementService.changePassword(user_id, dto);
            return ResponseEntity.ok(new ApiResponseDTO("비밀번호 변경이 완료되었습니다.", true, 200));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponseDTO(e.getMessage(), false, 401));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponseDTO("비밀번호 변경에 실패했습니다.", false, 500));
        }
    }
}
