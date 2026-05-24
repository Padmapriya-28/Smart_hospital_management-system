package com.hospital.dao;

import com.hospital.model.Bill;
import com.hospital.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {
    private static final String SELECT_ALL = "SELECT b.bill_id, b.patient_id, p.name AS patient_name, b.consultation_fee, b.medicine_charge, b.lab_charge, b.total_amount, b.bill_date, b.payment_status FROM bills b LEFT JOIN patients p ON b.patient_id = p.patient_id ORDER BY b.bill_id DESC";
    private static final String SELECT_BY_ID = "SELECT b.bill_id, b.patient_id, p.name AS patient_name, b.consultation_fee, b.medicine_charge, b.lab_charge, b.total_amount, b.bill_date, b.payment_status FROM bills b LEFT JOIN patients p ON b.patient_id = p.patient_id WHERE b.bill_id = ?";
    private static final String INSERT_SQL = "INSERT INTO bills (patient_id, consultation_fee, medicine_charge, lab_charge, total_amount, bill_date, payment_status) VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE bills SET patient_id = ?, consultation_fee = ?, medicine_charge = ?, lab_charge = ?, total_amount = ?, bill_date = ?, payment_status = ? WHERE bill_id = ?";
    private static final String DELETE_SQL = "DELETE FROM bills WHERE bill_id = ?";

    public List<Bill> findAll() {
        List<Bill> bills = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                bills.add(map(resultSet));
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load bills", exception);
        }
        return bills;
    }

    public Bill findById(int billId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID)) {
            statement.setInt(1, billId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to load bill", exception);
        }
        return null;
    }

    public void save(Bill bill) {
        boolean update = bill.getBillId() > 0;
        bill.setTotalAmount(bill.getConsultationFee() + bill.getMedicineCharge() + bill.getLabCharge());
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(update ? UPDATE_SQL : INSERT_SQL)) {
            statement.setInt(1, bill.getPatientId());
            statement.setDouble(2, bill.getConsultationFee());
            statement.setDouble(3, bill.getMedicineCharge());
            statement.setDouble(4, bill.getLabCharge());
            statement.setDouble(5, bill.getTotalAmount());
            statement.setString(6, bill.getBillDate());
            statement.setString(7, bill.getPaymentStatus());
            if (update) {
                statement.setInt(8, bill.getBillId());
            }
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to save bill", exception);
        }
    }

    public void delete(int billId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, billId);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException("Unable to delete bill", exception);
        }
    }

    private Bill map(ResultSet resultSet) throws SQLException {
        Bill bill = new Bill();
        bill.setBillId(resultSet.getInt("bill_id"));
        bill.setPatientId(resultSet.getInt("patient_id"));
        bill.setPatientName(resultSet.getString("patient_name"));
        bill.setConsultationFee(resultSet.getDouble("consultation_fee"));
        bill.setMedicineCharge(resultSet.getDouble("medicine_charge"));
        bill.setLabCharge(resultSet.getDouble("lab_charge"));
        bill.setTotalAmount(resultSet.getDouble("total_amount"));
        bill.setBillDate(resultSet.getString("bill_date"));
        bill.setPaymentStatus(resultSet.getString("payment_status"));
        return bill;
    }
}
