package com.gwp.gwpbackend.DTO.Pet;

import com.gwp.gwpbackend.Entity.PetType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PetUpdateResponseDTO {
    private Long petId;
    private String userId;
    private String petName;
    private PetType petType;
    private Integer level;
    private Integer health;
    private Integer happiness;
    private Integer hunger;
    private LocalDateTime updatedAt;
    private String message;
}
