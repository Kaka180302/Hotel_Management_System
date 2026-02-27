package com.anhka.manage_hotel.service;

import com.anhka.manage_hotel.entity.Room;

import java.util.List;
import java.util.Map;

public interface RoomService {
    List<Room> getAllRooms();
    Room addRoom(Room room);
    Room updateRoom(Room room, Long id);
    Room patchRoom(Long id, Map<String, Object> updates);
    Room getRoomById(Long id);
    void deleteRoom(Long id);

}
