package com.gwp.gwpbackend.Controller.Pet;

import com.gwp.gwpbackend.DTO.Pet.*;
import com.gwp.gwpbackend.Entity.PetEntity;
import com.gwp.gwpbackend.Service.Pet.PetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pets")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;

    /**
     * 펫 생성
     */
    @PostMapping
    public ResponseEntity<?> createPet(
            @RequestHeader(value = "X-User-Id", required = false) String userId,
            @RequestParam(value = "user_id", required = false) String paramUserId,
            @RequestBody CreatePetRequestDTO dto) {
        try {
            String actualUserId = userId != null ? userId : paramUserId;
            if (actualUserId == null || actualUserId.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("사용자 ID가 필요합니다.");
            }

            CreatePetResponseDTO response = petService.createPet(actualUserId, dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("펫 생성에 실패했습니다.");
        }
    }

    /**
     * 사용자 펫 목록 조회
     */
    @GetMapping("/{user_id}")
    public ResponseEntity<?> getPets(@PathVariable String user_id) {
        try {
            PetInfoResponseDTO response = petService.getPetsByUserId(user_id);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("펫 조회에 실패했습니다.");
        }
    }

    /**
     * 펫 정보 수정
     */
    @PutMapping("/{pet_id}")
    public ResponseEntity<?> updatePet(
            @PathVariable Long pet_id,
            @RequestBody PetUpdateRequestDTO dto) {
        try {
            PetUpdateResponseDTO response = petService.updatePet(pet_id, dto);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("펫 수정에 실패했습니다.");
        }
    }

    /**
     * 펫 능력치 조회
     */
    @GetMapping("/{pet_id}/stats")
    public ResponseEntity<?> getPetStats(@PathVariable Long pet_id) {
        try {
            PetStatResponsDTO response = petService.getPetStats(pet_id);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("펫 능력치 조회에 실패했습니다.");
        }
    }

    /**
     * 펫 쓰다듬기
     */
    @PostMapping("/{user_id}/petting")
    public ResponseEntity<?> petPet(@PathVariable String user_id) {
        try {
            // 사용자의 펫 목록에서 첫 번째 펫을 찾아서 쓰다듬기
            PetInfoResponseDTO petsResponse = petService.getPetsByUserId(user_id);
            if (petsResponse.getPets().isEmpty()) {
                throw new IllegalArgumentException("사용자의 펫이 존재하지 않습니다.");
            }

            Long petId = petsResponse.getPets().get(0).getPetId();
            PettingResponseDTO response = petService.petPet(user_id, petId);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("펫 쓰다듬기에 실패했습니다.");
        }
    }

    /**
     * 펫 산책하기
     */
    @PostMapping("/{user_id}/walk")
    public ResponseEntity<?> walkPet(@PathVariable String user_id) {
        try {
            // 사용자의 펫 목록에서 첫 번째 펫을 찾아서 산책하기
            PetInfoResponseDTO petsResponse = petService.getPetsByUserId(user_id);
            if (petsResponse.getPets().isEmpty()) {
                throw new IllegalArgumentException("사용자의 펫이 존재하지 않습니다.");
            }

            Long petId = petsResponse.getPets().get(0).getPetId();
            WalkResponseDTO response = petService.walkPet(user_id, petId);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("펫 산책에 실패했습니다.");
        }
    }
}
