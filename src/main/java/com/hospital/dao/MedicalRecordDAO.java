package com.hospital.dao;

import com.hospital.model.MedicalRecord;
import com.hospital.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicalRecordDAO {
    private static final String SELECT_ALL = "SELECT m.record_id, m.patient_id, p.name AS patient_name, m.doctor_id, d.name AS doctor_name, m.diagnosis, m.prescription, m.treatment, m.notes, m.record_date FROM medical_records m LEFT JOIN patients p ON m.patient_id = p.patient_id LEFT JOIN doctors d ON m.doctor_id = d.doctor_id ORDER BY m.record_id DESC";
    private static final String SELECT_BY_ID = "SELECT m.record_id, m.patient_id, p.name AS patient_name, m.doctor_id, d.name AS doctor_name, m.diagnosis, m.prescription, m.treatment, m.notes, m.record_date FROM medical_records m LEFT JOIN patients p ON m.patient_id = p.patient_id LEFT JOIN doctors d ON m.doctor_id = d.doctor_id WHERE m.record_id = ?";
    private static final String INSERT_SQL = "INSERT INTO medical_records (patient_id, doctor_id, diagnosis, prescription, treatment, notes, record_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE medical_records SET patient_id = ?, doctor_id = ?, diagnosis = ?, prescription = ?, treatment = ?, notes = ?, record_date = ? WHERE record_id = ?";
    private static final String DELETE_SQL = "DELETE FROM medical_records WHERE record_id = ?";

    public List<MedicalRecord> findAll() {
        List<MedicalRecord> records = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                records.add(map(resultSet));
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load medical records", exception);
        }
        return records;
    }

    public MedicalRecord findById(int recordId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID)) {
            statement.setInt(1, recordId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load medical record", exception);
        }
        return null;
    }

    public void save(MedicalRecord record) {
        boolean update = record.getRecordId() > 0;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(update ? UPDATE_SQL : INSERT_SQL)) {
            statement.setInt(1, record.getPatientId());
            statement.setInt(2, record.getDoctorId());
            statement.setString(3, record.getDiagnosis());
            statement.setString(4, record.getPrescription());
            statement.setString(5, record.getTreatment());
            statement.setString(6, record.getNotes());
            statement.setString(7, record.getRecordDate());
            if (update) {
                statement.setInt(8, record.getRecordId());
            }
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to save medical record", exception);
        }
    }

    public void delete(int recordId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, recordId);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to delete medical record", exception);
        }
    }

    private MedicalRecord map(ResultSet resultSet) throws SQLException {
        MedicalRecord record = new MedicalRecord();
        record.setRecordId(resultSet.getInt("record_id"));
        record.setPatientId(resultSet.getInt("patient_id"));
        record.setPatientName(resultSet.getString("patient_name"));
        record.setDoctorId(resultSet.getInt("doctor_id"));
        record.setDoctorName(resultSet.getString("doctor_name"));
        record.setDiagnosis(resultSet.getString("diagnosis"));
        record.setPrescription(resultSet.getString("prescription"));
        record.setTreatment(resultSet.getString("treatment"));
        record.setNotes(resultSet.getString("notes"));
        record.setRecordDate(resultSet.getString("record_date"));
        return record;
    }
}
