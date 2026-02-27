package com.anhka.manage_hotel.service.impl;

import com.anhka.manage_hotel.constant.BookingStatus;
import com.anhka.manage_hotel.dto.BookingResponseDTO;
import com.anhka.manage_hotel.entity.Booking;
import com.anhka.manage_hotel.entity.Customer;
import com.anhka.manage_hotel.entity.Room;
import com.anhka.manage_hotel.repository.BookingRepository;
import com.anhka.manage_hotel.repository.CustomerRepository;
import com.anhka.manage_hotel.repository.RoomRepository;
import com.anhka.manage_hotel.service.BookingService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {
    private BookingRepository bookingRepository;
    private RoomRepository roomRepository;
    private CustomerRepository customerRepository;

    public BookingServiceImpl(BookingRepository bookingRepository,
                              RoomRepository roomRepository,
                              CustomerRepository customerRepository){
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public List<BookingResponseDTO> getAllBookings(){
        return bookingRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    @Override
    public BookingResponseDTO getBookingById(Long id){
        Booking booking = bookingRepository.findById(id).orElse(null);
        return booking != null ? mapToDTO(booking) : null;
    }

    @Transactional
    @Override
    public BookingResponseDTO addBooking(Booking booking){

        //Lấy id phòng được booking.
        Room room = roomRepository.findById(booking.getRoom().getId())
                .orElseThrow(()-> new RuntimeException("Phòng này không tồn tại!"));

        Customer customer = customerRepository.findById(booking.getCustomer().getId())
                .orElseThrow(()-> new RuntimeException("Khách hàng này không tồn tại!"));
        //Lấy tất danh sách booking và ko phải là trạng thái cancelled của phòng này.
        List<Booking> activeBooking = bookingRepository.findAllByRoomIdAndStatusNot(room.getId(), BookingStatus.CANCELLED);

        //Kiểm tra lịch trống của phòng.
        for (Booking old : activeBooking){
            if (booking.getCheckIn().isBefore(old.getCheckOut())
            && booking.getCheckOut().isAfter(old.getCheckIn())){
                throw new RuntimeException("Phòng này đã có khách đặt trong thời gian này!");
            }
        }

        //Tính tổng tiền theo ngày khách ở phòng.
        long days = ChronoUnit.DAYS.between(booking.getCheckIn(), booking.getCheckOut());
        if (days <= 0) days = 1;
        BigDecimal total = room.getPrice().multiply(BigDecimal.valueOf(days));
        booking.setTotalPrice(total);
        booking.setCustomer(customer);
        booking.setRoom(room);

        booking.setStatus(BookingStatus.PENDING);

        Booking newBooking = bookingRepository.save(booking);

        return mapToDTO(newBooking);
    }

    @Override
    public BookingResponseDTO updateBooking(Booking newBooking, Long id){
        Booking oldBooking = bookingRepository.findById(id).orElseThrow(()-> new RuntimeException("Không có đơn đặt phòng này"));
        Room room = oldBooking.getRoom();
            oldBooking.setCheckIn(newBooking.getCheckIn());
            oldBooking.setCheckOut(newBooking.getCheckOut());
            if (newBooking.getCustomer() != null) {
                oldBooking.setCustomer(newBooking.getCustomer());
            }
            oldBooking.setStatus(newBooking.getStatus());

            long days = ChronoUnit.DAYS.between(newBooking.getCheckIn(), newBooking.getCheckOut());
            if (days <= 0) days = 1;
            BigDecimal newTotal = room.getPrice().multiply(BigDecimal.valueOf(days));

            oldBooking.setTotalPrice(newTotal);
            Booking updated = bookingRepository.save(oldBooking);

        return mapToDTO(updated);
    }

    @Override
    public void cancelBooking(Long id) {
        // TÌm id booking muốn huỷ lịch.
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Không tìm thấy đơn đặt phòng này!"));

        // Set lại trạng thái huỷ lịch.
        booking.setStatus(BookingStatus.CANCELLED);

        bookingRepository.save(booking);
    }

    private BookingResponseDTO mapToDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.setId(booking.getId());

        // Nhặt dữ liệu lồng nhau
        dto.setCustomerName(booking.getCustomer().getName());
        dto.setRoomNumber(booking.getRoom().getNumber());

        // Nhặt dữ liệu cơ bản
        dto.setCheckIn(booking.getCheckIn());
        dto.setCheckOut(booking.getCheckOut());
        dto.setTotalPrice(booking.getTotalPrice());
        dto.setStatus(String.valueOf(booking.getStatus()));

        return dto;
    }
}
