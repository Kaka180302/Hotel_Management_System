package com.anhka.Manage_Hotel.controller;

import com.anhka.Manage_Hotel.entity.Rooms;
import com.anhka.Manage_Hotel.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<Rooms> getAllRooms(){
        return roomService.getAllRooms();
    }

    @GetMapping("/{id}")
    public Rooms getRoomById(@PathVariable Long id){
        return roomService.getRoomById(id);
    }

    @PostMapping
    public Rooms addRoom(@RequestBody Rooms room){
        return roomService.addRoom(room);
    }

    @PutMapping("/{id}")
    public Rooms updateRoom(@RequestBody Rooms room, @PathVariable Long id){
        return roomService.updateRoom(room, id);
    }
    @DeleteMapping("/{id}")
    public void deleteRoomById(@PathVariable Long id){
        roomService.deleteRoom(id);
    }

}
