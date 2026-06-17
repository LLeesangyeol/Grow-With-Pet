package com.gwp.gwpbackend.Service.Pet;

import com.gwp.gwpbackend.DTO.Pet.*;
import com.gwp.gwpbackend.Entity.PetEntity;
import com.gwp.gwpbackend.Repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PetService {

    private final PetRepository petRepository;

    /**
     * 펫 생성
     */
    public CreatePetResponseDTO createPet(String userId, CreatePetRequestDTO dto) {
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("사용자 ID가 필요합니다.");
        }

        if (dto.getPetName() == null || dto.getPetName().isEmpty()) {
            throw new IllegalArgumentException("펫 이름이 필요합니다.");
        }

        if (dto.getPetType() == null) {
            throw new IllegalArgumentException("펫 종류가 필요합니다.");
        }

        PetEntity pet = PetEntity.builder()
                .userId(userId)
                .petName(dto.getPetName())
                .petType(dto.getPetType())
                .level(1)
                .health(100)
                .happiness(50)
                .hunger(50)
                .build();

        PetEntity savedPet = petRepository.save(pet);

        CreatePetResponseDTO response = new CreatePetResponseDTO();
        response.setPetId(savedPet.getPetId());
        response.setUserId(savedPet.getUserId());
        response.setPetName(savedPet.getPetName());
        response.setPetType(savedPet.getPetType());
        response.setLevel(savedPet.getLevel());
        response.setHealth(savedPet.getHealth());
        response.setHappiness(savedPet.getHappiness());
        response.setHunger(savedPet.getHunger());
        response.setCreatedAt(savedPet.getCreatedAt());

        return response;
    }

    /**
     * 사용자 펫 목록 조회
     */
    @Transactional(readOnly = true)
    public PetInfoResponseDTO getPetsByUserId(String userId) {
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("사용자 ID가 필요합니다.");
        }

        List<PetEntity> pets = petRepository.findAllByUserId(userId);

        List<PetInfoResponseDTO.PetInfo> petInfos = pets.stream()
                .map(pet -> new PetInfoResponseDTO.PetInfo(
                        pet.getPetId(),
                        pet.getPetName(),
                        pet.getPetType(),
                        pet.getLevel(),
                        pet.getHealth(),
                        pet.getHappiness(),
                        pet.getHunger(),
                        pet.getCreatedAt()
                ))
                .collect(Collectors.toList());

        return new PetInfoResponseDTO(petInfos);
    }

    /**
     * 펫 정보 수정
     */
    public PetUpdateResponseDTO updatePet(Long petId, PetUpdateRequestDTO dto) {
        PetEntity pet = petRepository.findById(petId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 펫입니다."));

        if (dto.getPetName() != null && !dto.getPetName().isEmpty()) {
            pet.setPetName(dto.getPetName());
        }

        if (dto.getPetType() != null) {
            pet.setPetType(dto.getPetType());
        }

        PetEntity updatedPet = petRepository.save(pet);

        PetUpdateResponseDTO response = new PetUpdateResponseDTO();
        response.setPetId(updatedPet.getPetId());
        response.setUserId(updatedPet.getUserId());
        response.setPetName(updatedPet.getPetName());
        response.setPetType(updatedPet.getPetType());
        response.setLevel(updatedPet.getLevel());
        response.setHealth(updatedPet.getHealth());
        response.setHappiness(updatedPet.getHappiness());
        response.setHunger(updatedPet.getHunger());
        response.setUpdatedAt(updatedPet.getUpdatedAt());
        response.setMessage("펫 정보가 수정되었습니다.");

        return response;
    }

    /**
     * 펫 능력치 조회
     */
    @Transactional(readOnly = true)
    public PetStatResponsDTO getPetStats(Long petId) {
        PetEntity pet = petRepository.findById(petId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 펫입니다."));

        return new PetStatResponsDTO(
                pet.getPetId(),
                pet.getPetName(),
                pet.getPetType(),
                pet.getLevel(),
                pet.getHealth(),
                pet.getHappiness(),
                pet.getHunger()
        );
    }

    /**
     * 펫 쓰다듬기 (행복도 증가)
     */
    public PettingResponseDTO petPet(String userId, Long petId) {
        PetEntity pet = petRepository.findByPetIdAndUserId(petId, userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않거나 본인의 펫이 아닙니다."));

        int previousHappiness = pet.getHappiness();
        int happinessIncrease = 10; // 쓰다듬기당 행복도 10 증가
        int newHappiness = Math.min(100, previousHappiness + happinessIncrease);

        pet.setHappiness(newHappiness);
        PetEntity updatedPet = petRepository.save(pet);

        PettingResponseDTO response = new PettingResponseDTO();
        response.setPetId(updatedPet.getPetId());
        response.setPetName(updatedPet.getPetName());
        response.setPreviousHappiness(previousHappiness);
        response.setNewHappiness(newHappiness);
        response.setHappinessIncrease(happinessIncrease);
        response.setPettingTime(LocalDateTime.now());
        response.setMessage(updatedPet.getPetName() + "을(를) 쓰다듬었습니다. 행복도가 " + happinessIncrease + " 증가했습니다!");

        return response;
    }

    /**
     * 펫 산책하기 (체력 증가, 배고픔 감소)
     */
    public WalkResponseDTO walkPet(String userId, Long petId) {
        PetEntity pet = petRepository.findByPetIdAndUserId(petId, userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않거나 본인의 펫이 아닙니다."));

        int previousHealth = pet.getHealth();
        int previousHunger = pet.getHunger();

        int healthIncrease = 15; // 산책당 체력 15 증가
        int hungerDecrease = 20; // 산책당 배고픔 20 감소

        int newHealth = Math.min(100, previousHealth + healthIncrease);
        int newHunger = Math.max(0, previousHunger - hungerDecrease);

        pet.setHealth(newHealth);
        pet.setHunger(newHunger);
        PetEntity updatedPet = petRepository.save(pet);

        WalkResponseDTO response = new WalkResponseDTO();
        response.setPetId(updatedPet.getPetId());
        response.setPetName(updatedPet.getPetName());
        response.setPreviousHealth(previousHealth);
        response.setNewHealth(newHealth);
        response.setPreviousHunger(previousHunger);
        response.setNewHunger(newHunger);
        response.setHealthIncrease(healthIncrease);
        response.setHungerDecrease(hungerDecrease);
        response.setWalkTime(LocalDateTime.now());
        response.setMessage(updatedPet.getPetName() + "과(와) 산책했습니다. 체력 +" + healthIncrease + ", 배고픔 -" + hungerDecrease + "!");

        return response;
    }
}
