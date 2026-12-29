package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.RobotWarsDao;
import com.xworkz.cothas.dto.RobotWarsDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RobotWarsDaoImpl implements RobotWarsDao {

    @Override
    public boolean saveRobot(RobotWarsDto robotWarsDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into robot_wars_table (bot_name, builder_team, weight_class, primary_weapon, entry_fee_paid) values (?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, robotWarsDto.getBotName());
                preparedStatement.setString(2, robotWarsDto.getBuilderTeam());
                preparedStatement.setString(3, robotWarsDto.getWeightClass());
                preparedStatement.setString(4, robotWarsDto.getPrimaryWeapon());
                preparedStatement.setDouble(5, robotWarsDto.getEntryFeePaid());

                int rows = preparedStatement.executeUpdate();

                return rows > 0;
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}