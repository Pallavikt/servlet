package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Time;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackSurveyDto {

    private String name;
    private String email;
    private long mobile;
    private Date visitDate;
    private int rating;
    private String recommend;
    private String ease;
    private String feature;
    private Time contactTime;
    private String website;
    private String category;
    private boolean resolved;
    private String orderId;
    private String color;
    private String comments;
}
