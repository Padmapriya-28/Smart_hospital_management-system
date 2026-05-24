package com.hospital.controller;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.dao.PatientDAO;
import com.hospital.model.Appointment;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AppointmentServlet extends BaseServlet {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final PatientDAO patientDAO = new PatientDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String editId = request.getParameter("editId");
        if (editId != null && !editId.trim().isEmpty()) {
            request.setAttribute("appointment", appointmentDAO.findById(parseInt(editId)));
        }
        request.setAttribute("appointments", appointmentDAO.findAll());
        request.setAttribute("patients", patientDAO.findAll());
        request.setAttribute("doctors", doctorDAO.findAll());
        request.getRequestDispatcher("/appointments.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("cancel".equalsIgnoreCase(action)) {
            appointmentDAO.updateStatus(parseInt(request.getParameter("appointmentId")), "Cancelled");
            flash(request, "Appointment cancelled successfully.", "success");
        } else if ("delete".equalsIgnoreCase(action)) {
            appointmentDAO.delete(parseInt(request.getParameter("appointmentId")));
            flash(request, "Appointment deleted successfully.", "success");
        } else {
            int appointmentId = parseInt(request.getParameter("appointmentId"));
            Appointment appointment = new Appointment();
            appointment.setAppointmentId(appointmentId);
            appointment.setPatientId(parseInt(request.getParameter("patientId")));
            appointment.setDoctorId(parseInt(request.getParameter("doctorId")));
            appointment.setAppointmentDate(request.getParameter("appointmentDate"));
            appointment.setAppointmentTime(request.getParameter("appointmentTime"));
            appointment.setStatus(request.getParameter("status"));
            appointment.setReason(request.getParameter("reason"));
            appointmentDAO.save(appointment);
            flash(request, appointmentId > 0 ? "Appointment updated successfully." : "Appointment booked successfully.", "success");
        }
        response.sendRedirect(request.getContextPath() + "/appointments");
    }
}
