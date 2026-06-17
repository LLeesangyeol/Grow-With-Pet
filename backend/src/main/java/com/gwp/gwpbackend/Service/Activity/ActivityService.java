package com.gwp.gwpbackend.Service.Activity;

import com.gwp.gwpbackend.DTO.Activity.*;
import com.gwp.gwpbackend.Entity.ActivityEntity;
import com.gwp.gwpbackend.Repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ActivityService {

    private final ActivityRepository activityRepository;

    /**
     * 활동 시작
     */
    public ActivityStartResponseDTO startActivity(String userId, ActivityStartRequestDTO dto) {
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("사용자 ID가 필요합니다.");
        }

        if (dto.getActivityType() == null || dto.getActivityType().isEmpty()) {
            throw new IllegalArgumentException("활동 종류가 필요합니다.");
        }

        // 이미 진행 중인 활동이 있는지 확인
        if (activityRepository.existsByUserIdAndStatus(userId, "ACTIVE")) {
            throw new IllegalArgumentException("이미 진행 중인 활동이 있습니다. 먼저 활동을 종료해주세요.");
        }

        ActivityEntity activity = ActivityEntity.builder()
                .userId(userId)
                .activityType(dto.getActivityType())
                .startedAt(LocalDateTime.now())
                .status("ACTIVE")
                .build();

        ActivityEntity savedActivity = activityRepository.save(activity);

        ActivityStartResponseDTO response = new ActivityStartResponseDTO();
        response.setActivityId(savedActivity.getActivityId());
        response.setUserId(savedActivity.getUserId());
        response.setActivityType(savedActivity.getActivityType());
        response.setStartedAt(savedActivity.getStartedAt());
        response.setStatus(savedActivity.getStatus());
        response.setMessage("활동이 시작되었습니다.");

        return response;
    }

    /**
     * 활동 종료
     */
    public ActivityEndResponseDTO endActivity(String userId) {
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("사용자 ID가 필요합니다.");
        }

        List<ActivityEntity> activeActivities = activityRepository.findAllByUserIdAndStatus(userId, "ACTIVE");
        if (activeActivities.isEmpty()) {
            throw new IllegalArgumentException("진행 중인 활동이 없습니다.");
        }

        ActivityEntity activity = activeActivities.get(0); // 하나만 있다고 가정

        LocalDateTime endedAt = LocalDateTime.now();
        long durationMinutes = ChronoUnit.MINUTES.between(activity.getStartedAt(), endedAt);

        activity.setEndedAt(endedAt);
        activity.setDurationMinutes((int) durationMinutes);
        activity.setStatus("COMPLETED");

        ActivityEntity updatedActivity = activityRepository.save(activity);

        ActivityEndResponseDTO response = new ActivityEndResponseDTO();
        response.setActivityId(updatedActivity.getActivityId());
        response.setUserId(updatedActivity.getUserId());
        response.setActivityType(updatedActivity.getActivityType());
        response.setStartedAt(updatedActivity.getStartedAt());
        response.setEndedAt(updatedActivity.getEndedAt());
        response.setDurationMinutes(updatedActivity.getDurationMinutes());
        response.setStatus(updatedActivity.getStatus());
        response.setMessage("활동이 종료되었습니다.");

        return response;
    }

    /**
     * 사용자 활동 기록 조회
     */
    @Transactional(readOnly = true)
    public ActivityInfoResponseDTO getUserActivities(String userId) {
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("사용자 ID가 필요합니다.");
        }

        List<ActivityEntity> activities = activityRepository.findAllByUserIdOrderByCreatedAtDesc(userId);

        List<ActivityInfoResponseDTO.ActivityInfo> activityInfos = activities.stream()
                .map(activity -> new ActivityInfoResponseDTO.ActivityInfo(
                        activity.getActivityId(),
                        activity.getActivityType(),
                        activity.getStartedAt(),
                        activity.getEndedAt(),
                        activity.getDurationMinutes(),
                        activity.getStatus(),
                        activity.getCreatedAt()
                ))
                .collect(Collectors.toList());

        return new ActivityInfoResponseDTO(activityInfos);
    }
}
