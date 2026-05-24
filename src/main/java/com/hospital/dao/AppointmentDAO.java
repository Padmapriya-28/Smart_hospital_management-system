package com.hospital.dao;

import com.hospital.model.Appointment;
import com.hospital.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {
    private static final String SELECT_ALL = "SELECT a.appointment_id, a.patient_id, p.name AS patient_name, a.doctor_id, d.name AS doctor_name, a.appointment_date, a.appointment_time, a.status, a.reason FROM appointments a LEFT JOIN patients p ON a.patient_id = p.patient_id LEFT JOIN doctors d ON a.doctor_id = d.doctor_id ORDER BY a.appointment_id DESC";
    private static final String SELECT_BY_ID = "SELECT a.appointment_id, a.patient_id, p.name AS patient_name, a.doctor_id, d.name AS doctor_name, a.appointment_date, a.appointment_time, a.status, a.reason FROM appointments a LEFT JOIN patients p ON a.patient_id = p.patient_id LEFT JOIN doctors d ON a.doctor_id = d.doctor_id WHERE a.appointment_id = ?";
    private static final String INSERT_SQL = "INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status, reason) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE appointments SET patient_id = ?, doctor_id = ?, appointment_date = ?, appointment_time = ?, status = ?, reason = ? WHERE appointment_id = ?";
    private static final String DELETE_SQL = "DELETE FROM appointments WHERE appointment_id = ?";
    private static final String UPDATE_STATUS_SQL = "UPDATE appointments SET status = ? WHERE appointment_id = ?";

    public List<Appointment> findAll() {
        List<Appointment> appointments = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                appointments.add(map(resultSet));
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load appointments", exception);
        }
        return appointments;
    }

    public Appointment findById(int appointmentId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID)) {
            statement.setInt(1, appointmentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load appointment", exception);
        }
        return null;
    }

    public void save(Appointment appointment) {
        boolean update = appointment.getAppointmentId() > 0;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(update ? UPDATE_SQL : INSERT_SQL)) {
            statement.setInt(1, appointment.getPatientId());
            statement.setInt(2, appointment.getDoctorId());
            statement.setString(3, appointment.getAppointmentDate());
            statement.setString(4, appointment.getAppointmentTime());
            statement.setString(5, appointment.getStatus());
            statement.setString(6, appointment.getReason());
            if (update) {
                statement.setInt(7, appointment.getAppointmentId());
            }
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to save appointment", exception);
        }
    }

    public void updateStatus(int appointmentId, String status) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_STATUS_SQL)) {
            statement.setString(1, status);
            statement.setInt(2, appointmentId);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to update appointment status", exception);
        }
    }

    public void delete(int appointmentId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, appointmentId);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to delete appointment", exception);
        }
    }

    private Appointment map(ResultSet resultSet) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(resultSet.getInt("appointment_id"));
        appointment.setPatientId(resultSet.getInt("patient_id"));
        appointment.setPatientName(resultSet.getString("patient_name"));
        appointment.setDoctorId(resultSet.getInt("doctor_id"));
        appointment.setDoctorName(resultSet.getString("doctor_name"));
        appointment.setAppointmentDate(resultSet.getString("appointment_date"));
        appointment.setAppointmentTime(resultSet.getString("appointment_time"));
        appointment.setStatus(resultSet.getString("status"));
        appointment.setReason(resultSet.getString("reason"));
        return appointment;
    }
}
