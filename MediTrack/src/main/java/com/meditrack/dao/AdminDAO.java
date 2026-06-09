package com.meditrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.meditrack.model.Admin;
import com.meditrack.util.DBConnection;

public class AdminDAO {

    // Admin Login
    public Admin login(String email, String password) {

        Admin admin = null;

        String sql =
                "SELECT * FROM admin_users WHERE email=? AND password=?";

        try (
                Connection connection = DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, email);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                admin = new Admin();

                admin.setId(resultSet.getInt("id"));
                admin.setFullName(resultSet.getString("full_name"));
                admin.setEmail(resultSet.getString("email"));
                admin.setPassword(resultSet.getString("password"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return admin;
    }
}