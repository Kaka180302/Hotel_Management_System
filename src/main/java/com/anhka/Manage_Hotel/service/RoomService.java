package com.anhka.Manage_Hotel.service;

import com.anhka.Manage_Hotel.entity.Rooms;

import java.util.List;

public interface RoomService {
    List<Rooms> getAllRooms();
    Rooms addRoom(Rooms room);
    Rooms updateRoom(Rooms room, Long id);
    Rooms getRoomById(Long id);
    void deleteRoom(Long id);

}
