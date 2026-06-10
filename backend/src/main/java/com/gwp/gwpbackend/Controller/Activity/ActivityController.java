package com.gwp.gwpbackend.Controller.Activity;

import com.gwp.gwpbackend.DTO.Activity.*;
import com.gwp.gwpbackend.Service.Activity.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    /**
     * 활동 시작
     */
    @PostMapping("/start")
    public ResponseEntity<?> startActivity(
            @RequestHeader(value = "X-User-Id", required = false) String userId,
            @RequestParam(value = "user_id", required = false) String paramUserId,
            @RequestBody ActivityStartRequestDTO dto) {
        try {
            String actualUserId = userId != null ? userId : paramUserId;
            if (actualUserId == null || actualUserId.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("사용자 ID가 필요합니다.");
            }

            ActivityStartResponseDTO response = activityService.startActivity(actualUserId, dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("활동 시작에 실패했습니다.");
        }
    }

    /**
     * 활동 종료
     */
    @PostMapping("/end")
    public ResponseEntity<?> endActivity(
            @RequestHeader(value = "X-User-Id", required = false) String userId,
            @RequestParam(value = "user_id", required = false) String paramUserId) {
        try {
            String actualUserId = userId != null ? userId : paramUserId;
            if (actualUserId == null || actualUserId.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("사용자 ID가 필요합니다.");
            }

            ActivityEndResponseDTO response = activityService.endActivity(actualUserId);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("활동 종료에 실패했습니다.");
        }
    }

    /**
     * 사용자 활동 기록 조회
     */
    @GetMapping("/{user_id}")
    public ResponseEntity<?> getUserActivities(@PathVariable String user_id) {
        try {
            ActivityInfoResponseDTO response = activityService.getUserActivities(user_id);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("활동 기록 조회에 실패했습니다.");
        }
    }
}
