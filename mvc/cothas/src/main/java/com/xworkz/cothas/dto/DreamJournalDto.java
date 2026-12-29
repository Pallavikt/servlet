package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DreamJournalDto {

    private String dreamerName;
    private Date dreamDate;
    private int lucidityLevel;
    private boolean recurringDream;
    private String dreamPlot;
}