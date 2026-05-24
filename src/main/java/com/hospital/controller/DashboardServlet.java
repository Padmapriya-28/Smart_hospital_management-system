package com.hospital.controller;

import com.hospital.dao.DashboardDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class DashboardServlet extends BaseServlet {
    private final DashboardDAO dashboardDAO = new DashboardDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("totalPatients", dashboardDAO.countPatients());
        request.setAttribute("totalDoctors", dashboardDAO.countDoctors());
        request.setAttribute("totalAppointments", dashboardDAO.countAppointments());
        request.setAttribute("totalBills", dashboardDAO.countBills());
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}
