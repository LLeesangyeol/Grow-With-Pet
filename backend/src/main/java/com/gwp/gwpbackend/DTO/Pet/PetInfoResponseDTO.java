package com.gwp.gwpbackend.DTO.Pet;

import com.gwp.gwpbackend.Entity.PetType;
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
public class PetInfoResponseDTO {
    private List<PetInfo> pets;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PetInfo {
        private Long petId;
        private String petName;
        private PetType petType;
        private Integer level;
        private Integer health;
        private Integer happiness;
        private Integer hunger;
        private LocalDateTime createdAt;
    }
}
