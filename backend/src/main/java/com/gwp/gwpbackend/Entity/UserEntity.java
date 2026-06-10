package com.gwp.gwpbackend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {

    @Id
    @Column(name = "user_id", length = 20)
    private String userId;

    @Column(nullable = false, unique = true, length = 30)
    private String email;

    @Column(name = "user_password", nullable = false, length = 30)
    private String userPassword;

    @Column(nullable = false, unique = true, length = 20)
    private String nickname;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}