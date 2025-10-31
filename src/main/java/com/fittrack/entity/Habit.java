package com.fittrack.entity;


import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;


@Entity @Table(name="habits")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Habit {
    @Id @Column(columnDefinition="uuid")
    private UUID id;


    @ManyToOne(optional=false)
    @JoinColumn(name="user_id")
    private User user;


    @Column(nullable=false, length=80)
    private String name;


    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private HabitType type; // WORKOUT, MEAL, WATER, SLEEP


    private BigDecimal target;
    private String unit;


    @Column(name="created_at") private Instant createdAt;
    @Column(name="updated_at") private Instant updatedAt;


    @PrePersist void onCreate(){ createdAt = updatedAt = Instant.now(); }
    @PreUpdate void onUpdate(){ updatedAt = Instant.now(); }
}