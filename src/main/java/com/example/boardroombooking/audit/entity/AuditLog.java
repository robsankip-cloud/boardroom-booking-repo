package com.example.boardroombooking.audit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import com.example.boardroombooking.common.model.BaseEntity;

@Entity
@Table(name = "audit_logs")
public class AuditLog extends BaseEntity {
}
