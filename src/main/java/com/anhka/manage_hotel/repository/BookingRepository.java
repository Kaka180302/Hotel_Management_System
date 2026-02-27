package com.anhka.manage_hotel.repository;

import com.anhka.manage_hotel.constant.BookingStatus;
import com.anhka.manage_hotel.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findAllByRoomIdAndStatusNot(Long roomId, Enum<BookingStatus> status);
    List<Booking> findByCustomerId(Long customerId);
}
