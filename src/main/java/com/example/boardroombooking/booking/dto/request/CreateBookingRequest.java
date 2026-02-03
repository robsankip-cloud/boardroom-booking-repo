package com.example.boardroombooking.booking.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Future;
import java.time.OffsetDateTime;

public class CreateBookingRequest {
    @NotNull
    private Long boardroomId;
    @NotNull
    private Long userId;
    @NotNull
    @Future
    private OffsetDateTime startTime;
    @NotNull
    @Future
    private OffsetDateTime endTime;

    public Long getBoardroomId() {
        return boardroomId;
    }

    public void setBoardroomId(Long boardroomId) {
        this.boardroomId = boardroomId;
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
}
