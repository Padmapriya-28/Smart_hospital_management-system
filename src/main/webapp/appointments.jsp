<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User,com.hospital.model.Appointment,com.hospital.model.Patient,com.hospital.model.Doctor,java.util.List" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    String pageTitle = "Appointments";
    String activeMenu = "appointments";
    Appointment appointment = (Appointment) request.getAttribute("appointment");
    List<Appointment> appointments = (List<Appointment>) request.getAttribute("appointments");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
    List<Doctor> doctors = (List<Doctor>) request.getAttribute("doctors");
%>
<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<%@ include file="/WEB-INF/jspf/messages.jspf" %>

<div class="surface-card">
    <h2 class="h5 mb-3"><%= appointment != null && appointment.getAppointmentId() > 0 ? "Update Appointment" : "Book Appointment" %></h2>
    <form method="post" action="<%= request.getContextPath() %>/appointments" class="row g-3">
        <input type="hidden" name="appointmentId" value="<%= appointment != null ? appointment.getAppointmentId() : 0 %>">
        <input type="hidden" name="action" value="save">
        <div class="col-md-4">
            <label class="form-label">Patient</label>
            <select class="form-select" name="patientId" required>
                <option value="">Select patient</option>
                <% if (patients != null) { %>
                    <% for (Patient patientItem : patients) { %>
                    <option value="<%= patientItem.getPatientId() %>" <%= appointment != null && appointment.getPatientId() == patientItem.getPatientId() ? "selected" : "" %>><%= patientItem.getPatientId() %> - <%= patientItem.getName() %></option>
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
                    <option value="<%= doctorItem.getDoctorId() %>" <%= appointment != null && appointment.getDoctorId() == doctorItem.getDoctorId() ? "selected" : "" %>><%= doctorItem.getDoctorId() %> - <%= doctorItem.getName() %></option>
                    <% } %>
                <% } %>
            </select>
        </div>
        <div class="col-md-2">
            <label class="form-label">Date</label>
            <input type="date" class="form-control" name="appointmentDate" value="<%= appointment != null ? appointment.getAppointmentDate() : "" %>" required>
        </div>
        <div class="col-md-2">
            <label class="form-label">Time</label>
            <input type="time" class="form-control" name="appointmentTime" value="<%= appointment != null ? appointment.getAppointmentTime() : "" %>" required>
        </div>
        <div class="col-md-4">
            <label class="form-label">Status</label>
            <select class="form-select" name="status" required>
                <option value="Scheduled" <%= appointment != null && "Scheduled".equalsIgnoreCase(appointment.getStatus()) ? "selected" : "" %>>Scheduled</option>
                <option value="Completed" <%= appointment != null && "Completed".equalsIgnoreCase(appointment.getStatus()) ? "selected" : "" %>>Completed</option>
                <option value="Cancelled" <%= appointment != null && "Cancelled".equalsIgnoreCase(appointment.getStatus()) ? "selected" : "" %>>Cancelled</option>
                <option value="Rescheduled" <%= appointment != null && "Rescheduled".equalsIgnoreCase(appointment.getStatus()) ? "selected" : "" %>>Rescheduled</option>
            </select>
        </div>
        <div class="col-md-8">
            <label class="form-label">Reason</label>
            <input type="text" class="form-control" name="reason" value="<%= appointment != null ? appointment.getReason() : "" %>">
        </div>
        <div class="col-12 d-flex gap-2">
            <button type="submit" class="btn btn-brand"><%= appointment != null && appointment.getAppointmentId() > 0 ? "Update Appointment" : "Book Appointment" %></button>
            <a href="<%= request.getContextPath() %>/appointments" class="btn btn-outline-secondary">Clear</a>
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
                    <th>Date</th>
                    <th>Time</th>
                    <th>Status</th>
                    <th>Reason</th>
                    <th class="actions-cell">Actions</th>
                </tr>
            </thead>
            <tbody>
                <% if (appointments != null && !appointments.isEmpty()) { %>
                    <% for (Appointment item : appointments) { %>
                    <tr>
                        <td><%= item.getAppointmentId() %></td>
                        <td><%= item.getPatientName() != null ? item.getPatientName() : item.getPatientId() %></td>
                        <td><%= item.getDoctorName() != null ? item.getDoctorName() : item.getDoctorId() %></td>
                        <td><%= item.getAppointmentDate() %></td>
                        <td><%= item.getAppointmentTime() %></td>
                        <td><span class="badge <%= "Completed".equalsIgnoreCase(item.getStatus()) ? "badge-success-soft" : ("Cancelled".equalsIgnoreCase(item.getStatus()) ? "badge-warning-soft" : "badge-soft") %>"><%= item.getStatus() %></span></td>
                        <td><%= item.getReason() != null ? item.getReason() : "" %></td>
                        <td class="actions-cell">
                            <a class="btn btn-sm btn-outline-primary" href="<%= request.getContextPath() %>/appointments?editId=<%= item.getAppointmentId() %>">Edit</a>
                            <form method="post" action="<%= request.getContextPath() %>/appointments" class="d-inline" onsubmit="return confirmDelete('Cancel this appointment?');">
                                <input type="hidden" name="action" value="cancel">
                                <input type="hidden" name="appointmentId" value="<%= item.getAppointmentId() %>">
                                <button class="btn btn-sm btn-outline-warning" type="submit">Cancel</button>
                            </form>
                            <form method="post" action="<%= request.getContextPath() %>/appointments" class="d-inline" onsubmit="return confirmDelete('Delete this appointment?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="appointmentId" value="<%= item.getAppointmentId() %>">
                                <button class="btn btn-sm btn-outline-danger" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                <% } else { %>
                    <tr>
                        <td colspan="8" class="text-center text-muted py-4">No appointment records found.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
