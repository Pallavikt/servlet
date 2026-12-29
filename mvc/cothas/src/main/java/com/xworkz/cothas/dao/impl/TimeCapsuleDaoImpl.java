package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.TimeCapsuleDao;
import com.xworkz.cothas.dto.TimeCapsuleDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TimeCapsuleDaoImpl implements TimeCapsuleDao {
    @Override
    public boolean saveTimeCapsule(TimeCapsuleDto timeCapsuleDto) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into time_capsule_table(sender_name,recipient_email,secret_message,unlock_date) values (?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                preparedStatement.setString(1,timeCapsuleDto.getSenderName());
                preparedStatement.setString(2,timeCapsuleDto.getRecipientEmail());
                preparedStatement.setString(3,timeCapsuleDto.getSecretMessage());
                preparedStatement.setDate(4,timeCapsuleDto.getUnlockDate());

                return preparedStatement.executeUpdate() > 0;
            }
        }catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
