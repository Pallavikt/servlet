package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.BountyBoardDao;
import com.xworkz.cothas.dto.BountyBoardDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BountyBoardDaoImpl implements BountyBoardDao {

    @Override
    public boolean saveBounty(BountyBoardDto bountyBoardDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into bounty_board_table (monster_name, danger_rank, reward_gold, last_seen_region, alive_only, posted_at) values (?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, bountyBoardDto.getMonsterName());
                preparedStatement.setString(2, bountyBoardDto.getDangerRank());
                preparedStatement.setInt(3, bountyBoardDto.getRewardGold());
                preparedStatement.setString(4, bountyBoardDto.getLastSeenRegion());
                preparedStatement.setBoolean(5, bountyBoardDto.isAliveOnly());
                preparedStatement.setTimestamp(6, bountyBoardDto.getPostedAt());

                int rows = preparedStatement.executeUpdate();

                return rows > 0;
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}