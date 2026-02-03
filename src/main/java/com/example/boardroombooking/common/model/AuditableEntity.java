package com.example.boardroombooking.common.model;

import jakarta.persistence.MappedSuperclass;
import java.time.Instant;

@MappedSuperclass
public abstract class AuditableEntity extends BaseEntity {
    private Instant createdAt = Instant.now();

    public Instant getCreatedAt() {
        return createdAt;
    }
}
