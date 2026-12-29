package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.DreamJournalDao;
import com.xworkz.cothas.dto.DreamJournalDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DreamJournalDaoImpl implements DreamJournalDao {

    @Override
    public boolean saveDream(DreamJournalDto dreamJournalDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into dream_journal_table (dreamer_name, dream_date, lucidity_level, recurring_dream, dream_plot) values (?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, dreamJournalDto.getDreamerName());
                preparedStatement.setDate(2, dreamJournalDto.getDreamDate());
                preparedStatement.setInt(3, dreamJournalDto.getLucidityLevel());
                preparedStatement.setBoolean(4, dreamJournalDto.isRecurringDream());
                preparedStatement.setString(5, dreamJournalDto.getDreamPlot());

                int rows = preparedStatement.executeUpdate();

                return rows > 0;
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}