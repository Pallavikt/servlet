package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleRegistrationDto {

    private String ownerName;
    private String email;
    private long mobile;
    private String vehicleNumber;
    private String make;
    private String model;
    private String vehicleType;
    private String fuelType;
    private int year;
    private Date purchaseDate;
    private String engineNumber;
    private String chassisNumber;
    private Date insuranceExpiry;
    private String notes;
    private String fileName;
}
