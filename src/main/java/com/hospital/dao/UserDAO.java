package com.hospital.dao;

import com.hospital.model.User;
import com.hospital.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
    private static final String AUTH_SQL = "SELECT user_id, username, password, role, created_at FROM users WHERE username = ? AND password = ?";

    public User authenticate(String username, String password) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(AUTH_SQL)) {
            statement.setString(1, username);
            statement.setString(2, password);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    User user = new User();
                    user.setUserId(resultSet.getInt("user_id"));
                    user.setUsername(resultSet.getString("username"));
                    user.setPassword(resultSet.getString("password"));
                    user.setRole(resultSet.getString("role"));
                    user.setCreatedAt(resultSet.getString("created_at"));
                    return user;
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to authenticate user", exception);
        }
        return null;
    }
}
