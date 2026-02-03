package com.example.boardroombooking.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.time.OffsetDateTime;
import com.example.boardroombooking.booking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        select count(b) > 0 from Booking b
        where b.boardroom.id = :boardroomId
          and b.status <> com.example.boardroombooking.booking.enums.BookingStatus.CANCELLED
          and b.startTime < :endTime
          and b.endTime > :startTime
    """)
    boolean existsOverlappingBooking(@Param("boardroomId") Long boardroomId,
                                     @Param("startTime") OffsetDateTime startTime,
                                     @Param("endTime") OffsetDateTime endTime);
}
