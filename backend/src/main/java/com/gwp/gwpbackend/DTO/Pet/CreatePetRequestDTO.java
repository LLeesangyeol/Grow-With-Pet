package com.gwp.gwpbackend.DTO.Pet;

import com.gwp.gwpbackend.Entity.PetType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreatePetRequestDTO {
    private String petName;
    private PetType petType;
}
