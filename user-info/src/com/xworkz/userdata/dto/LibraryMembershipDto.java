package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibraryMembershipDto {

    private String name;
    private String email;
    private long mobile;
    private Date dob;
    private String address;
    private String city;
    private int pincode;
    private String membership;
    private String occupation;
    private String institution;
    private Date joinDate;
    private int books;
    private String genre;
    private String website;
    private boolean updates;
}
