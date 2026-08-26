package com.drone.management.user.entity;

import com.drone.management.organisation.entity.Organisation;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
    name = "users",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_users_email",
            columnNames = "email"
        ),
        @UniqueConstraint(
            name = "uk_users_google_id",
            columnNames = "google_id"
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(
        name = "google_id",
        nullable = false,
        unique = true,
        length = 255
    )
    private String googleId;

    @Column(nullable = false, length = 50)
    @Builder.Default
    private String role = "USER";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "organisation_id",
        foreignKey = @ForeignKey(
            name = "fk_users_organisation"
        )
    )
    private Organisation organisation;

    @Column(
        name = "created_at",
        nullable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    @Column(
        name = "updated_at",
        nullable = false
    )
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();

        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}