package com.gwp.gwpbackend.DTO.Activity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActivityStartResponseDTO {
    private String activityId;
    private String userId;
    private String activityType;
    private LocalDateTime startedAt;
    private String status;
    private String message;
}
