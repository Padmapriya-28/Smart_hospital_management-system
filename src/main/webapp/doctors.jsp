<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User,com.hospital.model.Doctor,com.hospital.model.Department,java.util.List" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    String pageTitle = "Doctors";
    String activeMenu = "doctors";
    Doctor doctor = (Doctor) request.getAttribute("doctor");
    List<Doctor> doctors = (List<Doctor>) request.getAttribute("doctors");
    List<Department> departments = (List<Department>) request.getAttribute("departments");
    String search = (String) request.getAttribute("search");
    if (search == null) {
        search = "";
    }
%>
<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<%@ include file="/WEB-INF/jspf/messages.jspf" %>

<div class="surface-card">
    <div class="d-flex justify-content-between align-items-center flex-wrap gap-2 mb-3">
        <h2 class="h5 mb-0"><%= doctor != null && doctor.getDoctorId() > 0 ? "Update Doctor" : "Add Doctor" %></h2>
        <form class="d-flex gap-2" method="get" action="<%= request.getContextPath() %>/doctors">
            <input type="text" class="form-control" name="search" placeholder="Search by name or specialization" value="<%= search %>">
            <button class="btn btn-outline-secondary" type="submit">Search</button>
            <a class="btn btn-outline-secondary" href="<%= request.getContextPath() %>/doctors">Reset</a>
        </form>
    </div>
    <form method="post" action="<%= request.getContextPath() %>/doctors" class="row g-3">
        <input type="hidden" name="doctorId" value="<%= doctor != null ? doctor.getDoctorId() : 0 %>">
        <input type="hidden" name="action" value="save">
        <div class="col-md-6">
            <label class="form-label">Name</label>
            <input type="text" class="form-control" name="name" value="<%= doctor != null ? doctor.getName() : "" %>" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Specialization</label>
            <input type="text" class="form-control" name="specialization" value="<%= doctor != null ? doctor.getSpecialization() : "" %>" required>
        </div>
        <div class="col-md-4">
            <label class="form-label">Phone</label>
            <input type="text" class="form-control" name="phone" value="<%= doctor != null ? doctor.getPhone() : "" %>" required>
        </div>
        <div class="col-md-4">
            <label class="form-label">Email</label>
            <input type="email" class="form-control" name="email" value="<%= doctor != null ? doctor.getEmail() : "" %>">
        </div>
        <div class="col-md-4">
            <label class="form-label">Department</label>
            <select class="form-select" name="departmentId" required>
                <option value="">Select department</option>
                <% if (departments != null) { %>
                    <% for (Department departmentItem : departments) { %>
                    <option value="<%= departmentItem.getDepartmentId() %>" <%= doctor != null && doctor.getDepartmentId() == departmentItem.getDepartmentId() ? "selected" : "" %>><%= departmentItem.getName() %></option>
                    <% } %>
                <% } %>
            </select>
        </div>
        <div class="col-md-4">
            <label class="form-label">Availability</label>
            <input type="text" class="form-control" name="availability" placeholder="Mon-Fri / Evening" value="<%= doctor != null ? doctor.getAvailability() : "" %>" required>
        </div>
        <div class="col-12 d-flex gap-2">
            <button type="submit" class="btn btn-brand"><%= doctor != null && doctor.getDoctorId() > 0 ? "Update Doctor" : "Save Doctor" %></button>
            <a href="<%= request.getContextPath() %>/doctors" class="btn btn-outline-secondary">Clear</a>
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
                    <th>Specialization</th>
                    <th>Phone</th>
                    <th>Email</th>
                    <th>Department</th>
                    <th>Availability</th>
                    <th class="actions-cell">Actions</th>
                </tr>
            </thead>
            <tbody>
                <% if (doctors != null && !doctors.isEmpty()) { %>
                    <% for (Doctor item : doctors) { %>
                    <tr>
                        <td><%= item.getDoctorId() %></td>
                        <td><%= item.getName() %></td>
                        <td><%= item.getSpecialization() %></td>
                        <td><%= item.getPhone() %></td>
                        <td><%= item.getEmail() != null ? item.getEmail() : "" %></td>
                        <td><%= item.getDepartmentName() != null ? item.getDepartmentName() : "" %></td>
                        <td><%= item.getAvailability() %></td>
                        <td class="actions-cell">
                            <a class="btn btn-sm btn-outline-primary" href="<%= request.getContextPath() %>/doctors?editId=<%= item.getDoctorId() %>">Edit</a>
                            <form method="post" action="<%= request.getContextPath() %>/doctors" class="d-inline" onsubmit="return confirmDelete('Delete this doctor?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="doctorId" value="<%= item.getDoctorId() %>">
                                <button class="btn btn-sm btn-outline-danger" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                <% } else { %>
                    <tr>
                        <td colspan="8" class="text-center text-muted py-4">No doctor records found.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
