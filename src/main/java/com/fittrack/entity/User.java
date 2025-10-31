package com.fittrack.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;


@Entity @Table(name="users")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @Column(columnDefinition="uuid")
    private UUID id;
    @Column(nullable=false, unique=true, length=120)
    private String email;
    @Column(name="password_hash", nullable=false, length=200)
    private String passwordHash;
    @Column(nullable=false, length=20)
    private String role; // USER, ADMIN
}