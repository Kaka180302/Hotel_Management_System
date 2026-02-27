package com.anhka.manage_hotel.controller;

import com.anhka.manage_hotel.dto.ApiResponse;
import com.anhka.manage_hotel.dto.BookingResponseDTO;
import com.anhka.manage_hotel.entity.Booking;
import com.anhka.manage_hotel.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BookingResponseDTO>>> getAllBookings(){
        List<BookingResponseDTO> bookings = bookingService.getAllBookings();

        ApiResponse<List<BookingResponseDTO>> response = new ApiResponse<>(
          HttpStatus.OK.value(),
          "Lây danh sách thành công!",
                bookings
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookingResponseDTO>> getBookingById(@PathVariable Long id){
        BookingResponseDTO booking = bookingService.getBookingById(id);

        ApiResponse<BookingResponseDTO> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Lấy thông tin đặt phòng thành công!",
                booking
        );
        return booking != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookingResponseDTO>> addBooking(@RequestBody Booking booking){
        BookingResponseDTO newBooking = bookingService.addBooking(booking);

        ApiResponse<BookingResponseDTO> response = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Đã thêm booking thành công!",
                newBooking
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> updateBooking(@RequestBody Booking booking, @PathVariable Long id){
        BookingResponseDTO updated = bookingService.updateBooking(booking, id);

        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id){
        bookingService.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }
}
