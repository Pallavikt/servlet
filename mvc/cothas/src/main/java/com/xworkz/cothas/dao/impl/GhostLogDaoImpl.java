package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.GhostLogDao;
import com.xworkz.cothas.dto.GhostLogDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class GhostLogDaoImpl implements GhostLogDao {

    @Override
    public boolean saveGhostLog(GhostLogDto ghostLogDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into ghost_log_table(location_name,emf_reading,cold_spot_detected,activity_types) values (?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, ghostLogDto.getLocationName());
                preparedStatement.setDouble(2, ghostLogDto.getEmfReading());
                preparedStatement.setString(3, ghostLogDto.getColdSpotDetected());
                preparedStatement.setString(4, ghostLogDto.getActivityTypes());

                return preparedStatement.executeUpdate() > 0;
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}