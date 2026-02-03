package com.example.boardroombooking.booking.service.impl;

import java.time.OffsetDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.boardroombooking.boardroom.entity.Boardroom;
import com.example.boardroombooking.boardroom.repository.BoardroomRepository;
import com.example.boardroombooking.booking.dto.request.CreateBookingRequest;
import com.example.boardroombooking.booking.dto.response.BookingResponse;
import com.example.boardroombooking.booking.entity.Booking;
import com.example.boardroombooking.booking.enums.BookingStatus;
import com.example.boardroombooking.booking.repository.BookingRepository;
import com.example.boardroombooking.booking.service.BookingService;
import com.example.boardroombooking.common.exception.ConflictException;
import com.example.boardroombooking.common.exception.ResourceNotFoundException;
import com.example.boardroombooking.common.exception.ValidationException;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final BoardroomRepository boardroomRepository;

    public BookingServiceImpl(BookingRepository bookingRepository, BoardroomRepository boardroomRepository) {
        this.bookingRepository = bookingRepository;
        this.boardroomRepository = boardroomRepository;
    }

    @Override
    @Transactional
    public BookingResponse createBooking(CreateBookingRequest request) {
        if (request.getStartTime().isAfter(request.getEndTime())
            || request.getStartTime().isEqual(request.getEndTime())) {
            throw new ValidationException("Start time must be before end time.");
        }
        if (request.getStartTime().isBefore(OffsetDateTime.now())) {
            throw new ValidationException("Cannot book in the past.");
        }
        Boardroom boardroom = boardroomRepository.findById(request.getBoardroomId())
            .orElseThrow(() -> new ResourceNotFoundException("Boardroom not found."));
        boolean hasConflict = bookingRepository.existsOverlappingBooking(
            boardroom.getId(), request.getStartTime(), request.getEndTime());
        if (hasConflict) {
            throw new ConflictException("Boardroom already booked for the selected time.");
        }
        Booking booking = new Booking();
        booking.setBoardroom(boardroom);
        booking.setUserId(request.getUserId());
        booking.setStartTime(request.getStartTime());
        booking.setEndTime(request.getEndTime());
        booking.setStatus(BookingStatus.CONFIRMED);
        Booking saved = bookingRepository.save(booking);

        BookingResponse response = new BookingResponse();
        response.setId(saved.getId());
        response.setBoardroomId(boardroom.getId());
        response.setUserId(saved.getUserId());
        response.setStartTime(saved.getStartTime());
        response.setEndTime(saved.getEndTime());
        response.setStatus(saved.getStatus());
        return response;
    }
}
