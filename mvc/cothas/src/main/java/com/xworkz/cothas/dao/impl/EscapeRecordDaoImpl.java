package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.EscapeRecordDao;
import com.xworkz.cothas.dto.EscapeRecordDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EscapeRecordDaoImpl implements EscapeRecordDao {

    @Override
    public boolean saveRecord(EscapeRecordDto escapeRecordDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into escape_room_table (team_name, room_theme, completion_minutes, hints_used, escaped_in_time, final_score) values (?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, escapeRecordDto.getTeamName());
                preparedStatement.setString(2, escapeRecordDto.getRoomTheme());
                preparedStatement.setInt(3, escapeRecordDto.getCompletionMinutes());
                preparedStatement.setInt(4, escapeRecordDto.getHintsUsed());
                preparedStatement.setBoolean(5, escapeRecordDto.isEscapedInTime());
                preparedStatement.setInt(6, escapeRecordDto.getFinalScore());

                int rows = preparedStatement.executeUpdate();

                return rows > 0;
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}