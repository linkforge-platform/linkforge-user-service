package com.linkforge.linkforge_user_service.entity;


import com.linkforge.linkforge_user_service.enums.AccountStatus;
import com.linkforge.linkforge_user_service.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name="users")
@NoArgsConstructor
public class User {
    @Id
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @Column(name = "full_name",nullable = false,length = 100)
    private String fullName;

    @Column(name = "email",nullable = false,length=255)
    private String email;

    @Column(name = "password_hash",nullable = false,length = 255)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "role",nullable = false,length = 20)
    private Role role=Role.USER;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_status",nullable = false,length = 30)
    private AccountStatus accountStatus=AccountStatus.PENDING_VERIFICATION;


    @Column(name = "email_verified",nullable = false)
    private boolean emailVerified = false;

    @Column(name = "created_at",nullable = false,updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at",nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate(){
        if(id==null){
            id=UUID.randomUUID();
        }
        Instant now = Instant.now();
        createdAt=now;
        updatedAt=now;
    }

    @PreUpdate
    protected  void onUpdate(){
        updatedAt = Instant.now();
    }

}
