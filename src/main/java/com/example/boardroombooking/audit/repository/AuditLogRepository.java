package com.example.boardroombooking.audit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<Object, Long> {
}
