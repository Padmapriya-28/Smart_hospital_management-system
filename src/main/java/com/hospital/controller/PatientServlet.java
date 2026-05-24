package com.hospital.controller;

import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class PatientServlet extends BaseServlet {
    private final PatientDAO patientDAO = new PatientDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String editId = request.getParameter("editId");
        if (editId != null && !editId.trim().isEmpty()) {
            request.setAttribute("patient", patientDAO.findById(parseInt(editId)));
        }

        String search = request.getParameter("search");
        List<Patient> patients = search != null && !search.trim().isEmpty()
                ? patientDAO.search(search.trim())
                : patientDAO.findAll();
        request.setAttribute("patients", patients);
        request.setAttribute("search", search == null ? "" : search);
        request.getRequestDispatcher("/patients.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equalsIgnoreCase(action)) {
            patientDAO.delete(parseInt(request.getParameter("patientId")));
            flash(request, "Patient deleted successfully.", "success");
        } else {
            int patientId = parseInt(request.getParameter("patientId"));
            Patient patient = new Patient();
            patient.setPatientId(patientId);
            patient.setName(request.getParameter("name"));
            patient.setAge(parseInt(request.getParameter("age")));
            patient.setGender(request.getParameter("gender"));
            patient.setPhone(request.getParameter("phone"));
            patient.setEmail(request.getParameter("email"));
            patient.setAddress(request.getParameter("address"));
            patient.setBloodGroup(request.getParameter("bloodGroup"));
            patient.setDisease(request.getParameter("disease"));
            patient.setAdmissionDate(request.getParameter("admissionDate"));
            patientDAO.save(patient);
            flash(request, patientId > 0 ? "Patient updated successfully." : "Patient added successfully.", "success");
        }
        response.sendRedirect(request.getContextPath() + "/patients");
    }
}
