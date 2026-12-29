package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RobotWarsDto {

    private String botName;
    private String builderTeam;
    private String weightClass;
    private String primaryWeapon;
    private double entryFeePaid;
}