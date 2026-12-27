package com.xworkz.userdata.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.net.URL;
import java.sql.Time;
import java.sql.Date;

@Setter
@NoArgsConstructor
@Getter

public class CourseEnrollmentDto {
    private String fullName;
    private String email;
    private long phoneNo;
    private String course;
    private String qualification;
    private int graduationYear;
    private Date startDate;
    private String learningMode;
    private Time classTime;
    private String skillLevel;
    private String linkedInURL;
    private String gitHubURL;
    private int hoursPerWeek;
    private String marks;
    private boolean agreeToTerms;
    private String topicsToLearn;
}
