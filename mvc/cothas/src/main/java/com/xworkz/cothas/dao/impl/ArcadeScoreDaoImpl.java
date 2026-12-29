package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.ArcadeScoreDao;
import com.xworkz.cothas.dto.ArcadeScoreDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ArcadeScoreDaoImpl implements ArcadeScoreDao {

    @Override
    public boolean saveArcadeScore(ArcadeScoreDto arcadeScoreDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into arcade_score_table(player_initials,arcade_machine,final_score,coins_used) values (?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, arcadeScoreDto.getPlayerInitials());
                preparedStatement.setString(2, arcadeScoreDto.getArcadeMachine());
                preparedStatement.setLong(3, arcadeScoreDto.getFinalScore());
                preparedStatement.setInt(4, arcadeScoreDto.getCoinsUsed());

                return preparedStatement.executeUpdate() > 0;
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}