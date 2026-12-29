package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MediaItem {

    private String collectorName;
    private String albumTitle;
    private int releaseYear;
    private String mediaFormat;
    private String conditionGrade;
}