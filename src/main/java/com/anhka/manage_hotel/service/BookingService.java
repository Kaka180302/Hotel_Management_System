package com.anhka.manage_hotel.service;

import com.anhka.manage_hotel.dto.BookingResponseDTO;
import com.anhka.manage_hotel.entity.Booking;

import java.util.List;

public interface BookingService {
    List<BookingResponseDTO> getAllBookings();
    BookingResponseDTO getBookingById(Long id);

    BookingResponseDTO addBooking(Booking booking);

    BookingResponseDTO updateBooking(Booking booking, Long id);

    void cancelBooking(Long id);
}
