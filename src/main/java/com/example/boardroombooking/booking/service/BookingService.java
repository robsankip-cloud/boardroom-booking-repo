package com.example.boardroombooking.booking.service;

import com.example.boardroombooking.booking.dto.request.CreateBookingRequest;
import com.example.boardroombooking.booking.dto.response.BookingResponse;

public interface BookingService {
    BookingResponse createBooking(CreateBookingRequest request);
}
