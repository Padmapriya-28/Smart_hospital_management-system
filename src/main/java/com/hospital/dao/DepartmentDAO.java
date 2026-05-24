package com.hospital.dao;

import com.hospital.model.Department;
import com.hospital.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {
    private static final String SELECT_ALL = "SELECT department_id, name, description FROM departments ORDER BY name";
    private static final String SELECT_BY_ID = "SELECT department_id, name, description FROM departments WHERE department_id = ?";
    private static final String INSERT_SQL = "INSERT INTO departments (name, description) VALUES (?, ?)";
    private static final String UPDATE_SQL = "UPDATE departments SET name = ?, description = ? WHERE department_id = ?";
    private static final String DELETE_SQL = "DELETE FROM departments WHERE department_id = ?";

    public List<Department> findAll() {
        List<Department> departments = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Department department = new Department();
                department.setDepartmentId(resultSet.getInt("department_id"));
                department.setName(resultSet.getString("name"));
                department.setDescription(resultSet.getString("description"));
                departments.add(department);
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load departments", exception);
        }
        return departments;
    }

    public Department findById(int departmentId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID)) {
            statement.setInt(1, departmentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Department department = new Department();
                    department.setDepartmentId(resultSet.getInt("department_id"));
                    department.setName(resultSet.getString("name"));
                    department.setDescription(resultSet.getString("description"));
                    return department;
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load department", exception);
        }
        return null;
    }

    public void save(Department department) {
        boolean update = department.getDepartmentId() > 0;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(update ? UPDATE_SQL : INSERT_SQL)) {
            statement.setString(1, department.getName());
            statement.setString(2, department.getDescription());
            if (update) {
                statement.setInt(3, department.getDepartmentId());
            }
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to save department", exception);
        }
    }

    public void delete(int departmentId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, departmentId);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to delete department", exception);
        }
    }
}
