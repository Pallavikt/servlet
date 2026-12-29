package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GhostLogDto {

    private String locationName;
    private double emfReading;
    private String coldSpotDetected;
    private String activityTypes;
}