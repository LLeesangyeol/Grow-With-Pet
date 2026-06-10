package com.gwp.gwpbackend.DTO.Activity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActivityInfoResponseDTO {
    private List<ActivityInfo> activities;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ActivityInfo {
        private String activityId;
        private String activityType;
        private LocalDateTime startedAt;
        private LocalDateTime endedAt;
        private Integer durationMinutes;
        private String status;
        private LocalDateTime createdAt;
    }
}
