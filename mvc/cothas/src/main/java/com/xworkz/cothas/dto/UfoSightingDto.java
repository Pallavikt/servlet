package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UfoSightingDto {

    private String witnessAlias;
    private String coordinatesOrCity;
    private String craftShape;
    private Time sightingTime;
    private boolean abductionAttempted;
}