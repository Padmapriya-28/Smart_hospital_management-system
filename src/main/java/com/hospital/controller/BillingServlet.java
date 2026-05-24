package com.hospital.controller;

import com.hospital.dao.BillDAO;
import com.hospital.dao.PatientDAO;
import com.hospital.model.Bill;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class BillingServlet extends BaseServlet {
    private final BillDAO billDAO = new BillDAO();
    private final PatientDAO patientDAO = new PatientDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String editId = request.getParameter("editId");
        if (editId != null && !editId.trim().isEmpty()) {
            request.setAttribute("bill", billDAO.findById(parseInt(editId)));
        }
        request.setAttribute("bills", billDAO.findAll());
        request.setAttribute("patients", patientDAO.findAll());
        request.getRequestDispatcher("/billing.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equalsIgnoreCase(action)) {
            billDAO.delete(parseInt(request.getParameter("billId")));
            flash(request, "Bill deleted successfully.", "success");
        } else {
            int billId = parseInt(request.getParameter("billId"));
            Bill bill = new Bill();
            bill.setBillId(billId);
            bill.setPatientId(parseInt(request.getParameter("patientId")));
            bill.setConsultationFee(parseDouble(request.getParameter("consultationFee")));
            bill.setMedicineCharge(parseDouble(request.getParameter("medicineCharge")));
            bill.setLabCharge(parseDouble(request.getParameter("labCharge")));
            bill.setBillDate(request.getParameter("billDate"));
            bill.setPaymentStatus(request.getParameter("paymentStatus"));
            billDAO.save(bill);
            flash(request, billId > 0 ? "Bill updated successfully." : "Bill generated successfully.", "success");
        }
        response.sendRedirect(request.getContextPath() + "/billing");
    }
}
