<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User,com.hospital.model.Patient,java.util.List" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    String pageTitle = "Patients";
    String activeMenu = "patients";
    Patient patient = (Patient) request.getAttribute("patient");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
    String search = (String) request.getAttribute("search");
    if (search == null) {
        search = "";
    }
%>
<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<%@ include file="/WEB-INF/jspf/messages.jspf" %>

<div class="surface-card">
    <div class="d-flex justify-content-between align-items-center flex-wrap gap-2 mb-3">
        <h2 class="h5 mb-0"><%= patient != null && patient.getPatientId() > 0 ? "Update Patient" : "Add Patient" %></h2>
        <form class="d-flex gap-2" method="get" action="<%= request.getContextPath() %>/patients">
            <input type="text" class="form-control" name="search" placeholder="Search by name, phone, or ID" value="<%= search %>">
            <button class="btn btn-outline-secondary" type="submit">Search</button>
            <a class="btn btn-outline-secondary" href="<%= request.getContextPath() %>/patients">Reset</a>
        </form>
    </div>
    <form method="post" action="<%= request.getContextPath() %>/patients" class="row g-3">
        <input type="hidden" name="patientId" value="<%= patient != null ? patient.getPatientId() : 0 %>">
        <input type="hidden" name="action" value="save">
        <div class="col-md-6">
            <label class="form-label">Name</label>
            <input type="text" class="form-control" name="name" value="<%= patient != null ? patient.getName() : "" %>" required>
        </div>
        <div class="col-md-3">
            <label class="form-label">Age</label>
            <input type="number" class="form-control" name="age" min="0" value="<%= patient != null ? patient.getAge() : 0 %>" required>
        </div>
        <div class="col-md-3">
            <label class="form-label">Gender</label>
            <select class="form-select" name="gender" required>
                <option value="">Select</option>
                <option <%= patient != null && "Male".equalsIgnoreCase(patient.getGender()) ? "selected" : "" %>>Male</option>
                <option <%= patient != null && "Female".equalsIgnoreCase(patient.getGender()) ? "selected" : "" %>>Female</option>
                <option <%= patient != null && "Other".equalsIgnoreCase(patient.getGender()) ? "selected" : "" %>>Other</option>
            </select>
        </div>
        <div class="col-md-4">
            <label class="form-label">Phone</label>
            <input type="text" class="form-control" name="phone" value="<%= patient != null ? patient.getPhone() : "" %>" required>
        </div>
        <div class="col-md-4">
            <label class="form-label">Email</label>
            <input type="email" class="form-control" name="email" value="<%= patient != null ? patient.getEmail() : "" %>">
        </div>
        <div class="col-md-4">
            <label class="form-label">Blood Group</label>
            <input type="text" class="form-control" name="bloodGroup" value="<%= patient != null ? patient.getBloodGroup() : "" %>">
        </div>
        <div class="col-md-8">
            <label class="form-label">Address</label>
            <input type="text" class="form-control" name="address" value="<%= patient != null ? patient.getAddress() : "" %>">
        </div>
        <div class="col-md-4">
            <label class="form-label">Admission Date</label>
            <input type="date" class="form-control" name="admissionDate" value="<%= patient != null ? patient.getAdmissionDate() : "" %>" required>
        </div>
        <div class="col-12">
            <label class="form-label">Disease</label>
            <input type="text" class="form-control" name="disease" value="<%= patient != null ? patient.getDisease() : "" %>">
        </div>
        <div class="col-12 d-flex gap-2">
            <button type="submit" class="btn btn-brand"><%= patient != null && patient.getPatientId() > 0 ? "Update Patient" : "Save Patient" %></button>
            <a href="<%= request.getContextPath() %>/patients" class="btn btn-outline-secondary">Clear</a>
        </div>
    </form>
</div>

<div class="surface-card mt-3">
    <div class="table-responsive">
        <table class="table align-middle">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Age</th>
                    <th>Gender</th>
                    <th>Phone</th>
                    <th>Email</th>
                    <th>Blood Group</th>
                    <th>Disease</th>
                    <th>Admission Date</th>
                    <th class="actions-cell">Actions</th>
                </tr>
            </thead>
            <tbody>
                <% if (patients != null && !patients.isEmpty()) { %>
                    <% for (Patient item : patients) { %>
                    <tr>
                        <td><%= item.getPatientId() %></td>
                        <td><%= item.getName() %></td>
                        <td><%= item.getAge() %></td>
                        <td><%= item.getGender() %></td>
                        <td><%= item.getPhone() %></td>
                        <td><%= item.getEmail() != null ? item.getEmail() : "" %></td>
                        <td><%= item.getBloodGroup() != null ? item.getBloodGroup() : "" %></td>
                        <td><%= item.getDisease() != null ? item.getDisease() : "" %></td>
                        <td><%= item.getAdmissionDate() %></td>
                        <td class="actions-cell">
                            <a class="btn btn-sm btn-outline-primary" href="<%= request.getContextPath() %>/patients?editId=<%= item.getPatientId() %>">Edit</a>
                            <form method="post" action="<%= request.getContextPath() %>/patients" class="d-inline" onsubmit="return confirmDelete('Delete this patient?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="patientId" value="<%= item.getPatientId() %>">
                                <button class="btn btn-sm btn-outline-danger" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                <% } else { %>
                    <tr>
                        <td colspan="10" class="text-center text-muted py-4">No patient records found.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
