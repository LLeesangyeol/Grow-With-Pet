package com.gwp.gwpbackend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Pets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "user_id", nullable = false, length = 20)
    private String userId;

    @Column(name = "pet_name", nullable = false, length = 30)
    private String petName;

    @Column(name = "pet_type", nullable = false)
    @Convert(converter = PetTypeConverter.class)
    private PetType petType;

    @Builder.Default
    @Column(name = "level", nullable = false)
    private Integer level = 1;

    @Builder.Default
    @Column(name = "health", nullable = false)
    private Integer health = 100;

    @Builder.Default
    @Column(name = "happiness", nullable = false)
    private Integer happiness = 50;

    @Builder.Default
    @Column(name = "hunger", nullable = false)
    private Integer hunger = 50;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
