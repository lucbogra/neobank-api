package com.neobank.infrastructure.persistence.entity;

import com.neobank.domain.identity.UserStatus;
import jakarta.persistence.*;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String password;

    // Setters (nécessaires pour JPA)
    @Setter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Constructeur par défaut (obligatoire pour JPA)
    protected UserEntity() {}

    public UserEntity(UUID id, String fullName, String email, String phone, String password, UserStatus status, LocalDateTime createdAt) {
        this.id         = id;
        this.fullName   = fullName;
        this.email      = email;
        this.phone      = phone;
        this.password   = password;
        this.status     = status;
        this.createdAt  = createdAt;
    }

    // Getters (nécessaires pour JPA)
    public UUID getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getPassword() { return password; }
    public UserStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

}
