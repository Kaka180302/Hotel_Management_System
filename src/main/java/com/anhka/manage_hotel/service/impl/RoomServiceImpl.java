package com.anhka.manage_hotel.service.impl;

import com.anhka.manage_hotel.entity.Room;
import com.anhka.manage_hotel.repository.RoomRepository;
import com.anhka.manage_hotel.service.RoomService;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

@Service
public class RoomServiceImpl implements RoomService {
    private RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository){
        this.roomRepository = roomRepository;
    }
    @Override
    public List<Room> getAllRooms(){
        return roomRepository.findAll();
    }

    @Override
    public Room addRoom(Room room){
        return roomRepository.save(room);
    }

    @Override
    public Room getRoomById(Long id){
        return roomRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteRoom(Long id){
        roomRepository.deleteById(id);
    }

    @Override
    public Room updateRoom(Room newRoom, Long id){
        Room room = roomRepository.findById(id).orElse(null);

        if(room != null){
            room.setNumber(newRoom.getNumber());
            room.setType(newRoom.getType());
            room.setPrice(newRoom.getPrice());
            room.setAvailable(newRoom.isAvailable());
            return roomRepository.save(room);
        }
        return null;
    }

    @Override
    public Room patchRoom(Long id, Map<String, Object> updates){
        Room room = roomRepository.findById(id).orElse(null);

        if (room != null){
            updates.forEach((key, value) -> {
                Field field = ReflectionUtils.findField(Room.class, key);
                if (field != null){
                    field.setAccessible(true);
                }
                ReflectionUtils.setField(field, room, value);
            });
            return roomRepository.save(room);
        }

        return null;
    }
}
