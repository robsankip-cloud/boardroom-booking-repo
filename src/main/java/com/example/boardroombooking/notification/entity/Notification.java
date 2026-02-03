package com.example.boardroombooking.notification.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import com.example.boardroombooking.common.model.BaseEntity;

@Entity
@Table(name = "notifications")
public class Notification extends BaseEntity {
}
