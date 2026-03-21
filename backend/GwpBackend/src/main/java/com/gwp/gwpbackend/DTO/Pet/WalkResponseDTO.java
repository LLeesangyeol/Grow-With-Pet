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
public class WalkResponseDTO {
    private Long petId;
    private String petName;
    private Integer previousHealth;
    private Integer newHealth;
    private Integer previousHunger;
    private Integer newHunger;
    private Integer healthIncrease;
    private Integer hungerDecrease;
    private LocalDateTime walkTime;
    private String message;
}
