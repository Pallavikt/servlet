package com.xworkz.cothas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BountyBoardDto {

    private String monsterName;
    private String dangerRank;
    private int rewardGold;
    private String lastSeenRegion;
    private boolean aliveOnly;
    private Timestamp postedAt;
}