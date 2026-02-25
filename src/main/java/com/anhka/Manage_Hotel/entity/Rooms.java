package com.anhka.Manage_Hotel.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "room")
public class Rooms {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String numberRoom;
    private String typeRoom;
    private Double price;
    private boolean isAvailable;
}
