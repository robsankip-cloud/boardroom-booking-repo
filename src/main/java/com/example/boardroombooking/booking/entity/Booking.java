package com.example.boardroombooking.booking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import com.example.boardroombooking.boardroom.entity.Boardroom;
import com.example.boardroombooking.booking.enums.BookingStatus;
import com.example.boardroombooking.common.model.SoftDeleteEntity;

@Entity
@Table(name = "bookings")
public class Booking extends SoftDeleteEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "boardroom_id", nullable = false)
    private Boardroom boardroom;
    private Long userId;
    private OffsetDateTime startTime;
    private OffsetDateTime endTime;
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    public Boardroom getBoardroom() {
        return boardroom;
    }

    public void setBoardroom(Boardroom boardroom) {
        this.boardroom = boardroom;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public OffsetDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(OffsetDateTime startTime) {
        this.startTime = startTime;
    }

    public OffsetDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(OffsetDateTime endTime) {
        this.endTime = endTime;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }
}
