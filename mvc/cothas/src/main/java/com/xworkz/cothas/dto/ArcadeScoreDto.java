package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArcadeScoreDto {

    private String playerInitials;
    private String arcadeMachine;
    private long finalScore;
    private int coinsUsed;
}