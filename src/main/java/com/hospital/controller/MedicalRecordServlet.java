package com.hospital.controller;

import com.hospital.dao.DoctorDAO;
import com.hospital.dao.MedicalRecordDAO;
import com.hospital.dao.PatientDAO;
import com.hospital.model.MedicalRecord;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class MedicalRecordServlet extends BaseServlet {
    private final MedicalRecordDAO medicalRecordDAO = new MedicalRecordDAO();
    private final PatientDAO patientDAO = new PatientDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String editId = request.getParameter("editId");
        if (editId != null && !editId.trim().isEmpty()) {
            request.setAttribute("medicalRecord", medicalRecordDAO.findById(parseInt(editId)));
        }
        request.setAttribute("medicalRecords", medicalRecordDAO.findAll());
        request.setAttribute("patients", patientDAO.findAll());
        request.setAttribute("doctors", doctorDAO.findAll());
        request.getRequestDispatcher("/medical-records.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equalsIgnoreCase(action)) {
            medicalRecordDAO.delete(parseInt(request.getParameter("recordId")));
            flash(request, "Medical record deleted successfully.", "success");
        } else {
            int recordId = parseInt(request.getParameter("recordId"));
            MedicalRecord record = new MedicalRecord();
            record.setRecordId(recordId);
            record.setPatientId(parseInt(request.getParameter("patientId")));
            record.setDoctorId(parseInt(request.getParameter("doctorId")));
            record.setDiagnosis(request.getParameter("diagnosis"));
            record.setPrescription(request.getParameter("prescription"));
            record.setTreatment(request.getParameter("treatment"));
            record.setNotes(request.getParameter("notes"));
            record.setRecordDate(request.getParameter("recordDate"));
            medicalRecordDAO.save(record);
            flash(request, recordId > 0 ? "Medical record updated successfully." : "Medical record added successfully.", "success");
        }
        response.sendRedirect(request.getContextPath() + "/medical-records");
    }
}
