package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EscapeRecordDto {

    private String teamName;
    private String roomTheme;
    private int completionMinutes;
    private int hintsUsed;
    private boolean escapedInTime;
    private int finalScore;
}