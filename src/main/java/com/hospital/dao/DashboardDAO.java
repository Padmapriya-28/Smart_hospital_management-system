package com.hospital.dao;

import com.hospital.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardDAO {
    public int countPatients() {
        return count("SELECT COUNT(*) AS total FROM patients");
    }

    public int countDoctors() {
        return count("SELECT COUNT(*) AS total FROM doctors");
    }

    public int countAppointments() {
        return count("SELECT COUNT(*) AS total FROM appointments");
    }

    public int countBills() {
        return count("SELECT COUNT(*) AS total FROM bills");
    }

    private int count(String sql) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getInt("total");
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load dashboard metrics", exception);
        }
        return 0;
    }
}
