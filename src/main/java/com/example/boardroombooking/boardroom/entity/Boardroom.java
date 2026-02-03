package com.example.boardroombooking.boardroom.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import com.example.boardroombooking.common.model.SoftDeleteEntity;

@Entity
@Table(name = "boardrooms")
public class Boardroom extends SoftDeleteEntity {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
