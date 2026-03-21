package com.gwp.gwpbackend.Repository;

import com.gwp.gwpbackend.Entity.PetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PetRepository extends JpaRepository<PetEntity, Long> {
    List<PetEntity> findAllByUserId(String userId);
    Optional<PetEntity> findByPetIdAndUserId(Long petId, String userId);
    boolean existsByPetId(Long petId);
}
