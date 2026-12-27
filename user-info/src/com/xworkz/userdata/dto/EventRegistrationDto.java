package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Time;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventRegistrationDto {

    private String name;
    private String email;
    private long mobile;
    private Date eventDate;
    private int tickets;
    private String ticketType;
    private String organization;
    private String designation;
    private String city;
    private String meal;
    private Time arrivalTime;
    private String tshirtSize;
    private String website;
    private boolean newsletter;
    private String comments;
}
