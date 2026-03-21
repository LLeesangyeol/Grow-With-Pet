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
public class CreatePetResponseDTO {
    private Long petId;
    private String userId;
    private String petName;
    private PetType petType;
    private Integer level;
    private Integer health;
    private Integer happiness;
    private Integer hunger;
    private LocalDateTime createdAt;

    public CreatePetResponseDTO(Long petId, String userId, String petName, PetType petType, Integer level, Integer health, Integer happiness, Integer hunger) {
        this.petId = petId;
        this.userId = userId;
        this.petName = petName;
        this.petType = petType;
        this.level = level;
        this.health = health;
        this.happiness = happiness;
        this.hunger = hunger;
        this.createdAt = LocalDateTime.now();
    }
}
