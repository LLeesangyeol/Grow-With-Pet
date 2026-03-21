package com.gwp.gwpbackend.Repository;

import com.gwp.gwpbackend.Entity.ActivityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ActivityRepository extends JpaRepository<ActivityEntity, String> {
    List<ActivityEntity> findAllByUserIdOrderByCreatedAtDesc(String userId);
    List<ActivityEntity> findAllByUserIdAndStatus(String userId, String status);
    boolean existsByUserIdAndStatus(String userId, String status);
}
