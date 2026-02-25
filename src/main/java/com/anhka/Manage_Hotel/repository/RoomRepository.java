package com.anhka.Manage_Hotel.repository;

import com.anhka.Manage_Hotel.entity.Rooms;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Rooms, Long> {
}
