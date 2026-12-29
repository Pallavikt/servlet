package com.xworkz.cothas.dao.impl;

import com.xworkz.cothas.dao.MediaDAO;
import com.xworkz.cothas.dto.MediaItem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MediaDAOImpl implements MediaDAO {

    @Override
    public boolean save(MediaItem item) {

        String url = "jdbc:mysql://localhost:3306/cothas_db";
        String user = "root";
        String password = "1234";

        String insertQuery = "insert into media_item_table (collector_name, album_title, release_year, media_format, condition_grade) values (?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, item.getCollectorName());
                preparedStatement.setString(2, item.getAlbumTitle());
                preparedStatement.setInt(3, item.getReleaseYear());
                preparedStatement.setString(4, item.getMediaFormat());
                preparedStatement.setString(5, item.getConditionGrade());

                int rows = preparedStatement.executeUpdate();

                return rows > 0;
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}