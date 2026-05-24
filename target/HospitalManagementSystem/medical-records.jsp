<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User,com.hospital.model.MedicalRecord,com.hospital.model.Patient,com.hospital.model.Doctor,java.util.List" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    String pageTitle = "Medical Records";
    String activeMenu = "medicalRecords";
    MedicalRecord medicalRecord = (MedicalRecord) request.getAttribute("medicalRecord");
    List<MedicalRecord> medicalRecords = (List<MedicalRecord>) request.getAttribute("medicalRecords");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
    List<Doctor> doctors = (List<Doctor>) request.getAttribute("doctors");
%>
<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<%@ include file="/WEB-INF/jspf/messages.jspf" %>

<div class="surface-card">
    <h2 class="h5 mb-3"><%= medicalRecord != null && medicalRecord.getRecordId() > 0 ? "Update Medical Record" : "Add Medical Record" %></h2>
    <form method="post" action="<%= request.getContextPath() %>/medical-records" class="row g-3">
        <input type="hidden" name="recordId" value="<%= medicalRecord != null ? medicalRecord.getRecordId() : 0 %>">
        <input type="hidden" name="action" value="save">
        <div class="col-md-4">
            <label class="form-label">Patient</label>
            <select class="form-select" name="patientId" required>
                <option value="">Select patient</option>
                <% if (patients != null) { %>
                    <% for (Patient patientItem : patients) { %>
                    <option value="<%= patientItem.getPatientId() %>" <%= medicalRecord != null && medicalRecord.getPatientId() == patientItem.getPatientId() ? "selected" : "" %>><%= patientItem.getPatientId() %> - <%= patientItem.getName() %></option>
                    <% } %>
                <% } %>
            </select>
        </div>
        <div class="col-md-4">
            <label class="form-label">Doctor</label>
            <select class="form-select" name="doctorId" required>
                <option value="">Select doctor</option>
                <% if (doctors != null) { %>
                    <% for (Doctor doctorItem : doctors) { %>
                    <option value="<%= doctorItem.getDoctorId() %>" <%= medicalRecord != null && medicalRecord.getDoctorId() == doctorItem.getDoctorId() ? "selected" : "" %>><%= doctorItem.getDoctorId() %> - <%= doctorItem.getName() %></option>
                    <% } %>
                <% } %>
            </select>
        </div>
        <div class="col-md-4">
            <label class="form-label">Record Date</label>
            <input type="date" class="form-control" name="recordDate" value="<%= medicalRecord != null ? medicalRecord.getRecordDate() : "" %>" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Diagnosis</label>
            <input type="text" class="form-control" name="diagnosis" value="<%= medicalRecord != null ? medicalRecord.getDiagnosis() : "" %>" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Prescription</label>
            <input type="text" class="form-control" name="prescription" value="<%= medicalRecord != null ? medicalRecord.getPrescription() : "" %>">
        </div>
        <div class="col-12">
            <label class="form-label">Treatment</label>
            <textarea class="form-control" name="treatment" rows="2"><%= medicalRecord != null && medicalRecord.getTreatment() != null ? medicalRecord.getTreatment() : "" %></textarea>
        </div>
        <div class="col-12">
            <label class="form-label">Doctor Notes</label>
            <textarea class="form-control" name="notes" rows="2"><%= medicalRecord != null && medicalRecord.getNotes() != null ? medicalRecord.getNotes() : "" %></textarea>
        </div>
        <div class="col-12 d-flex gap-2">
            <button type="submit" class="btn btn-brand"><%= medicalRecord != null && medicalRecord.getRecordId() > 0 ? "Update Record" : "Save Record" %></button>
            <a href="<%= request.getContextPath() %>/medical-records" class="btn btn-outline-secondary">Clear</a>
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
                    <th>Doctor</th>
                    <th>Diagnosis</th>
                    <th>Prescription</th>
                    <th>Treatment</th>
                    <th>Notes</th>
                    <th>Date</th>
                    <th class="actions-cell">Actions</th>
                </tr>
            </thead>
            <tbody>
                <% if (medicalRecords != null && !medicalRecords.isEmpty()) { %>
                    <% for (MedicalRecord item : medicalRecords) { %>
                    <tr>
                        <td><%= item.getRecordId() %></td>
                        <td><%= item.getPatientName() != null ? item.getPatientName() : item.getPatientId() %></td>
                        <td><%= item.getDoctorName() != null ? item.getDoctorName() : item.getDoctorId() %></td>
                        <td><%= item.getDiagnosis() %></td>
                        <td><%= item.getPrescription() != null ? item.getPrescription() : "" %></td>
                        <td><%= item.getTreatment() != null ? item.getTreatment() : "" %></td>
                        <td><%= item.getNotes() != null ? item.getNotes() : "" %></td>
                        <td><%= item.getRecordDate() %></td>
                        <td class="actions-cell">
                            <a class="btn btn-sm btn-outline-primary" href="<%= request.getContextPath() %>/medical-records?editId=<%= item.getRecordId() %>">Edit</a>
                            <form method="post" action="<%= request.getContextPath() %>/medical-records" class="d-inline" onsubmit="return confirmDelete('Delete this medical record?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="recordId" value="<%= item.getRecordId() %>">
                                <button class="btn btn-sm btn-outline-danger" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                <% } else { %>
                    <tr>
                        <td colspan="9" class="text-center text-muted py-4">No medical records found.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
