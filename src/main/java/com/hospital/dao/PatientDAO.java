package com.hospital.dao;

import com.hospital.model.Patient;
import com.hospital.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    private static final String SELECT_ALL = "SELECT patient_id, name, age, gender, phone, email, address, blood_group, disease, admission_date FROM patients ORDER BY patient_id DESC";
    private static final String SELECT_BY_ID = "SELECT patient_id, name, age, gender, phone, email, address, blood_group, disease, admission_date FROM patients WHERE patient_id = ?";
    private static final String SEARCH_SQL = "SELECT patient_id, name, age, gender, phone, email, address, blood_group, disease, admission_date FROM patients WHERE name LIKE ? OR phone LIKE ? OR CAST(patient_id AS CHAR) LIKE ? ORDER BY patient_id DESC";
    private static final String INSERT_SQL = "INSERT INTO patients (name, age, gender, phone, email, address, blood_group, disease, admission_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE patients SET name = ?, age = ?, gender = ?, phone = ?, email = ?, address = ?, blood_group = ?, disease = ?, admission_date = ? WHERE patient_id = ?";
    private static final String DELETE_SQL = "DELETE FROM patients WHERE patient_id = ?";

    public List<Patient> findAll() {
        List<Patient> patients = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                patients.add(map(resultSet));
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load patients", exception);
        }
        return patients;
    }

    public List<Patient> search(String keyword) {
        List<Patient> patients = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SEARCH_SQL)) {
            String searchText = "%" + keyword + "%";
            statement.setString(1, searchText);
            statement.setString(2, searchText);
            statement.setString(3, searchText);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    patients.add(map(resultSet));
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to search patients", exception);
        }
        return patients;
    }

    public Patient findById(int patientId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID)) {
            statement.setInt(1, patientId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load patient", exception);
        }
        return null;
    }

    public void save(Patient patient) {
        boolean update = patient.getPatientId() > 0;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(update ? UPDATE_SQL : INSERT_SQL)) {
            statement.setString(1, patient.getName());
            statement.setInt(2, patient.getAge());
            statement.setString(3, patient.getGender());
            statement.setString(4, patient.getPhone());
            statement.setString(5, patient.getEmail());
            statement.setString(6, patient.getAddress());
            statement.setString(7, patient.getBloodGroup());
            statement.setString(8, patient.getDisease());
            statement.setString(9, patient.getAdmissionDate());
            if (update) {
                statement.setInt(10, patient.getPatientId());
            }
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to save patient", exception);
        }
    }

    public void delete(int patientId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, patientId);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to delete patient", exception);
        }
    }

    private Patient map(ResultSet resultSet) throws SQLException {
        Patient patient = new Patient();
        patient.setPatientId(resultSet.getInt("patient_id"));
        patient.setName(resultSet.getString("name"));
        patient.setAge(resultSet.getInt("age"));
        patient.setGender(resultSet.getString("gender"));
        patient.setPhone(resultSet.getString("phone"));
        patient.setEmail(resultSet.getString("email"));
        patient.setAddress(resultSet.getString("address"));
        patient.setBloodGroup(resultSet.getString("blood_group"));
        patient.setDisease(resultSet.getString("disease"));
        patient.setAdmissionDate(resultSet.getString("admission_date"));
        return patient;
    }
}
