package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TimeCapsuleDto {
    private String senderName;
    private String recipientEmail;
    private String secretMessage;
    private Date unlockDate;
}
