package com.example.boardroombooking.boardroom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.boardroombooking.boardroom.entity.Boardroom;

public interface BoardroomRepository extends JpaRepository<Boardroom, Long> {
}
