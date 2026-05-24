package com.hospital.controller;

import com.hospital.dao.DepartmentDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.model.Doctor;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class DoctorServlet extends BaseServlet {
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String editId = request.getParameter("editId");
        if (editId != null && !editId.trim().isEmpty()) {
            request.setAttribute("doctor", doctorDAO.findById(parseInt(editId)));
        }

        String search = request.getParameter("search");
        List<Doctor> doctors = search != null && !search.trim().isEmpty()
                ? doctorDAO.search(search.trim())
                : doctorDAO.findAll();
        request.setAttribute("doctors", doctors);
        request.setAttribute("departments", departmentDAO.findAll());
        request.setAttribute("search", search == null ? "" : search);
        request.getRequestDispatcher("/doctors.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equalsIgnoreCase(action)) {
            doctorDAO.delete(parseInt(request.getParameter("doctorId")));
            flash(request, "Doctor deleted successfully.", "success");
        } else {
            int doctorId = parseInt(request.getParameter("doctorId"));
            Doctor doctor = new Doctor();
            doctor.setDoctorId(doctorId);
            doctor.setName(request.getParameter("name"));
            doctor.setSpecialization(request.getParameter("specialization"));
            doctor.setPhone(request.getParameter("phone"));
            doctor.setEmail(request.getParameter("email"));
            doctor.setDepartmentId(parseInt(request.getParameter("departmentId")));
            doctor.setAvailability(request.getParameter("availability"));
            doctorDAO.save(doctor);
            flash(request, doctorId > 0 ? "Doctor updated successfully." : "Doctor added successfully.", "success");
        }
        response.sendRedirect(request.getContextPath() + "/doctors");
    }
}
