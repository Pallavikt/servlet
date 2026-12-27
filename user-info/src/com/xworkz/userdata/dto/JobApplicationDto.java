package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationDto {

    private String firstName;
    private String lastName;
    private String email;
    private long mobile;
    private Date dob;
    private String gender;
    private String qualification;
    private int graduationYear;
    private String position;
    private String experience;
    private double expectedSalary;
    private Date availableDate;
    private String portfolio;
    private String coverLetter;
    private String resumeFileName;
}
