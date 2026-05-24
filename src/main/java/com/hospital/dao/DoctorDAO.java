package com.hospital.dao;

import com.hospital.model.Doctor;
import com.hospital.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    private static final String SELECT_ALL = "SELECT d.doctor_id, d.name, d.specialization, d.phone, d.email, d.department_id, dep.name AS department_name, d.availability FROM doctors d LEFT JOIN departments dep ON d.department_id = dep.department_id ORDER BY d.doctor_id DESC";
    private static final String SELECT_BY_ID = "SELECT d.doctor_id, d.name, d.specialization, d.phone, d.email, d.department_id, dep.name AS department_name, d.availability FROM doctors d LEFT JOIN departments dep ON d.department_id = dep.department_id WHERE d.doctor_id = ?";
    private static final String SEARCH_SQL = "SELECT d.doctor_id, d.name, d.specialization, d.phone, d.email, d.department_id, dep.name AS department_name, d.availability FROM doctors d LEFT JOIN departments dep ON d.department_id = dep.department_id WHERE d.name LIKE ? OR d.specialization LIKE ? ORDER BY d.doctor_id DESC";
    private static final String INSERT_SQL = "INSERT INTO doctors (name, specialization, phone, email, department_id, availability) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE doctors SET name = ?, specialization = ?, phone = ?, email = ?, department_id = ?, availability = ? WHERE doctor_id = ?";
    private static final String DELETE_SQL = "DELETE FROM doctors WHERE doctor_id = ?";

    public List<Doctor> findAll() {
        List<Doctor> doctors = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                doctors.add(map(resultSet));
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load doctors", exception);
        }
        return doctors;
    }

    public List<Doctor> search(String keyword) {
        List<Doctor> doctors = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SEARCH_SQL)) {
            String searchText = "%" + keyword + "%";
            statement.setString(1, searchText);
            statement.setString(2, searchText);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    doctors.add(map(resultSet));
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to search doctors", exception);
        }
        return doctors;
    }

    public Doctor findById(int doctorId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID)) {
            statement.setInt(1, doctorId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load doctor", exception);
        }
        return null;
    }

    public void save(Doctor doctor) {
        boolean update = doctor.getDoctorId() > 0;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(update ? UPDATE_SQL : INSERT_SQL)) {
            statement.setString(1, doctor.getName());
            statement.setString(2, doctor.getSpecialization());
            statement.setString(3, doctor.getPhone());
            statement.setString(4, doctor.getEmail());
            statement.setInt(5, doctor.getDepartmentId());
            statement.setString(6, doctor.getAvailability());
            if (update) {
                statement.setInt(7, doctor.getDoctorId());
            }
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to save doctor", exception);
        }
    }

    public void delete(int doctorId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, doctorId);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to delete doctor", exception);
        }
    }

    private Doctor map(ResultSet resultSet) throws SQLException {
        Doctor doctor = new Doctor();
        doctor.setDoctorId(resultSet.getInt("doctor_id"));
        doctor.setName(resultSet.getString("name"));
        doctor.setSpecialization(resultSet.getString("specialization"));
        doctor.setPhone(resultSet.getString("phone"));
        doctor.setEmail(resultSet.getString("email"));
        doctor.setDepartmentId(resultSet.getInt("department_id"));
        doctor.setDepartmentName(resultSet.getString("department_name"));
        doctor.setAvailability(resultSet.getString("availability"));
        return doctor;
    }
}
