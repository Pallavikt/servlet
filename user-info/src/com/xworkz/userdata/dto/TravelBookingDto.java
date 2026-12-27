package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Time;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravelBookingDto {

    private String travellerName;
    private String email;
    private long mobile;
    private String fromCity;
    private String destination;
    private Date departureDate;
    private Date returnDate;
    private int travellers;
    private String classType;
    private String transport;
    private Time departureTime;
    private double budget;
    private String passport;
    private String meal;
    private String requests;
}
