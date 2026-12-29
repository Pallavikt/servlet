package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CyberOrderDto {

    private int orderId;
    private String runnerHandle;
    private String implantName;
    private int humanityCost;
    private double cryptoCredits;
}