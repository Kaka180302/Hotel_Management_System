package com.anhka.Manage_Hotel.service.impl;

import com.anhka.Manage_Hotel.entity.Rooms;
import com.anhka.Manage_Hotel.repository.RoomRepository;
import com.anhka.Manage_Hotel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {
    @Autowired
    private RoomRepository roomRepository;

    @Override
    public List<Rooms> getAllRooms(){
        return roomRepository.findAll();
    }

    @Override
    public Rooms addRoom(Rooms room){
        return roomRepository.save(room);
    }

    @Override
    public Rooms getRoomById(Long id){
        return roomRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteRoom(Long id){
        roomRepository.deleteById(id);
    }

    @Override
    public Rooms updateRoom(Rooms newRoom, Long id){
        Rooms room = roomRepository.findById(id).orElse(null);

        if(room != null){
            room.setNumberRoom(newRoom.getNumberRoom());
            room.setTypeRoom(newRoom.getTypeRoom());
            room.setPrice(newRoom.getPrice());
            room.setAvailable(newRoom.isAvailable());
            return roomRepository.save(room);
        }
        return null;
    }
}
