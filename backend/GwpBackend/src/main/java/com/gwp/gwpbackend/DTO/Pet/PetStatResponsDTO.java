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
public class PetStatResponsDTO {
    private Long petId;
    private String petName;
    private PetType petType;
    private Integer level;
    private Integer health;
    private Integer happiness;
    private Integer hunger;
}
