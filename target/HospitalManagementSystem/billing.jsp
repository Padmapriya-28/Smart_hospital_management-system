<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User,com.hospital.model.Bill,com.hospital.model.Patient,java.util.List" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    String pageTitle = "Billing";
    String activeMenu = "billing";
    Bill bill = (Bill) request.getAttribute("bill");
    List<Bill> bills = (List<Bill>) request.getAttribute("bills");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
%>
<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<%@ include file="/WEB-INF/jspf/messages.jspf" %>

<div class="surface-card">
    <h2 class="h5 mb-3"><%= bill != null && bill.getBillId() > 0 ? "Update Bill" : "Generate Bill" %></h2>
    <form method="post" action="<%= request.getContextPath() %>/billing" class="row g-3" oninput="calculateBillTotal()">
        <input type="hidden" name="billId" value="<%= bill != null ? bill.getBillId() : 0 %>">
        <input type="hidden" name="action" value="save">
        <div class="col-md-4">
            <label class="form-label">Patient</label>
            <select class="form-select" name="patientId" required>
                <option value="">Select patient</option>
                <% if (patients != null) { %>
                    <% for (Patient patientItem : patients) { %>
                    <option value="<%= patientItem.getPatientId() %>" <%= bill != null && bill.getPatientId() == patientItem.getPatientId() ? "selected" : "" %>><%= patientItem.getPatientId() %> - <%= patientItem.getName() %></option>
                    <% } %>
                <% } %>
            </select>
        </div>
        <div class="col-md-2">
            <label class="form-label">Consultation Fee</label>
            <input id="consultationFee" type="number" step="0.01" min="0" class="form-control" name="consultationFee" value="<%= bill != null ? bill.getConsultationFee() : 0 %>" required>
        </div>
        <div class="col-md-2">
            <label class="form-label">Medicine Charge</label>
            <input id="medicineCharge" type="number" step="0.01" min="0" class="form-control" name="medicineCharge" value="<%= bill != null ? bill.getMedicineCharge() : 0 %>" required>
        </div>
        <div class="col-md-2">
            <label class="form-label">Lab Charge</label>
            <input id="labCharge" type="number" step="0.01" min="0" class="form-control" name="labCharge" value="<%= bill != null ? bill.getLabCharge() : 0 %>" required>
        </div>
        <div class="col-md-2">
            <label class="form-label">Total Amount</label>
            <input id="totalAmount" type="number" step="0.01" class="form-control" value="<%= bill != null ? bill.getTotalAmount() : 0 %>" readonly>
        </div>
        <div class="col-md-4">
            <label class="form-label">Bill Date</label>
            <input type="date" class="form-control" name="billDate" value="<%= bill != null ? bill.getBillDate() : "" %>" required>
        </div>
        <div class="col-md-4">
            <label class="form-label">Payment Status</label>
            <select class="form-select" name="paymentStatus" required>
                <option value="Pending" <%= bill != null && "Pending".equalsIgnoreCase(bill.getPaymentStatus()) ? "selected" : "" %>>Pending</option>
                <option value="Paid" <%= bill != null && "Paid".equalsIgnoreCase(bill.getPaymentStatus()) ? "selected" : "" %>>Paid</option>
                <option value="Partially Paid" <%= bill != null && "Partially Paid".equalsIgnoreCase(bill.getPaymentStatus()) ? "selected" : "" %>>Partially Paid</option>
            </select>
        </div>
        <div class="col-12 d-flex gap-2">
            <button type="submit" class="btn btn-brand"><%= bill != null && bill.getBillId() > 0 ? "Update Bill" : "Save Bill" %></button>
            <a href="<%= request.getContextPath() %>/billing" class="btn btn-outline-secondary">Clear</a>
        </div>
    </form>
</div>

<div class="surface-card mt-3">
    <div class="table-responsive">
        <table class="table align-middle">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Patient</th>
                    <th>Consultation</th>
                    <th>Medicine</th>
                    <th>Lab</th>
                    <th>Total</th>
                    <th>Bill Date</th>
                    <th>Status</th>
                    <th class="actions-cell">Actions</th>
                </tr>
            </thead>
            <tbody>
                <% if (bills != null && !bills.isEmpty()) { %>
                    <% for (Bill item : bills) { %>
                    <tr>
                        <td><%= item.getBillId() %></td>
                        <td><%= item.getPatientName() != null ? item.getPatientName() : item.getPatientId() %></td>
                        <td><%= String.format("%.2f", item.getConsultationFee()) %></td>
                        <td><%= String.format("%.2f", item.getMedicineCharge()) %></td>
                        <td><%= String.format("%.2f", item.getLabCharge()) %></td>
                        <td><strong><%= String.format("%.2f", item.getTotalAmount()) %></strong></td>
                        <td><%= item.getBillDate() %></td>
                        <td><span class="badge <%= "Paid".equalsIgnoreCase(item.getPaymentStatus()) ? "badge-success-soft" : "badge-soft" %>"><%= item.getPaymentStatus() %></span></td>
                        <td class="actions-cell">
                            <a class="btn btn-sm btn-outline-primary" href="<%= request.getContextPath() %>/billing?editId=<%= item.getBillId() %>">Edit</a>
                            <form method="post" action="<%= request.getContextPath() %>/billing" class="d-inline" onsubmit="return confirmDelete('Delete this bill?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="billId" value="<%= item.getBillId() %>">
                                <button class="btn btn-sm btn-outline-danger" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                <% } else { %>
                    <tr>
                        <td colspan="9" class="text-center text-muted py-4">No billing records found.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
