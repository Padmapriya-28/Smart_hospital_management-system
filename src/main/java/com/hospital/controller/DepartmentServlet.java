package com.hospital.controller;

import com.hospital.dao.DepartmentDAO;
import com.hospital.model.Department;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class DepartmentServlet extends BaseServlet {
    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String editId = request.getParameter("editId");
        if (editId != null && !editId.trim().isEmpty()) {
            request.setAttribute("department", departmentDAO.findById(parseInt(editId)));
        }
        List<Department> departments = departmentDAO.findAll();
        request.setAttribute("departments", departments);
        request.getRequestDispatcher("/departments.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equalsIgnoreCase(action)) {
            departmentDAO.delete(parseInt(request.getParameter("departmentId")));
            flash(request, "Department deleted successfully.", "success");
        } else {
            Department department = new Department();
            department.setDepartmentId(parseInt(request.getParameter("departmentId")));
            department.setName(request.getParameter("name"));
            department.setDescription(request.getParameter("description"));
            departmentDAO.save(department);
            flash(request, department.getDepartmentId() > 0 ? "Department updated successfully." : "Department added successfully.", "success");
        }
        response.sendRedirect(request.getContextPath() + "/departments");
    }
}
