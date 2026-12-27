package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDto {

    private String firstName;
    private String lastName;
    private String email;
    private long mobile;
    private long altMobile;
    private int age;
    private String gender;
    private Date dob;
    private String nationality;
    private String bloodGroup;
    private String maritalStatus;
    private String occupation;
    private double income;
    private String website;
    private String comment;
    private String fileName;
}
