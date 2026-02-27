package com.anhka.manage_hotel.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String gender;
    private LocalDate birthday;
    private String phone;
    private String address;
    private String identityCard;
    private String email;
    private String nationality;

    @Column(columnDefinition = "TEXT")
    private String note;
}
