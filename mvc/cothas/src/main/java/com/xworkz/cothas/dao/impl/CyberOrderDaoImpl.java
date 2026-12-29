package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.CyberOrderDao;
import com.xworkz.cothas.dto.CyberOrderDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CyberOrderDaoImpl implements CyberOrderDao {

    @Override
    public int saveCyberOrder(CyberOrderDto cyberOrderDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into cyberware_order_table(runner_handle,implant_name,humanity_cost,crypto_credits) values (?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS)) {

                preparedStatement.setString(1, cyberOrderDto.getRunnerHandle());
                preparedStatement.setString(2, cyberOrderDto.getImplantName());
                preparedStatement.setInt(3, cyberOrderDto.getHumanityCost());
                preparedStatement.setDouble(4, cyberOrderDto.getCryptoCredits());

                int rows = preparedStatement.executeUpdate();

                if (rows > 0) {

                    try (ResultSet resultSet = preparedStatement.getGeneratedKeys()) {

                        if (resultSet.next()) {

                            int orderId = resultSet.getInt(1);

                            cyberOrderDto.setOrderId(orderId);

                            return orderId;
                        }
                    }
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}