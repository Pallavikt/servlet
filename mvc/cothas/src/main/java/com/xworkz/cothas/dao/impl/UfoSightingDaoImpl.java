package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.UfoSightingDao;
import com.xworkz.cothas.dto.UfoSightingDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UfoSightingDaoImpl implements UfoSightingDao {

    @Override
    public boolean saveUfoSighting(UfoSightingDto ufoSightingDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into ufo_sighting_table(witness_alias,coordinates_or_city,craft_shape,sighting_time,abduction_attempted) values (?,?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, ufoSightingDto.getWitnessAlias());
                preparedStatement.setString(2, ufoSightingDto.getCoordinatesOrCity());
                preparedStatement.setString(3, ufoSightingDto.getCraftShape());
                preparedStatement.setTime(4, ufoSightingDto.getSightingTime());
                preparedStatement.setBoolean(5, ufoSightingDto.isAbductionAttempted());

                return preparedStatement.executeUpdate() > 0;
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}