package com.gwp.gwpbackend.DTO.Pet;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PettingResponseDTO {
    private Long petId;
    private String petName;
    private Integer previousHappiness;
    private Integer newHappiness;
    private Integer happinessIncrease;
    private LocalDateTime pettingTime;
    private String message;
}
