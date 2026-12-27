package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Time;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HotelBookingDto {

    private String guestName;
    private String email;
    private long mobile;
    private Date checkIn;
    private Date checkOut;
    private Time arrivalTime;
    private int guests;
    private int rooms;
    private String roomType;
    private String bedType;
    private int floor;
    private double budget;
    private String idProof;
    private String roomColor;
    private String requests;
    private String fileName;
}
