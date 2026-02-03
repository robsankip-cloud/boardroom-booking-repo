package com.example.boardroombooking.auth.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import com.example.boardroombooking.common.model.BaseEntity;

@Entity
@Table(name = "refreshtokens")
public class RefreshToken extends BaseEntity {
}
