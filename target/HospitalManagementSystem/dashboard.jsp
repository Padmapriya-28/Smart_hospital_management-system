<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    String pageTitle = "Dashboard";
    String activeMenu = "dashboard";
    Integer totalPatientsObj = (Integer) request.getAttribute("totalPatients");
    Integer totalDoctorsObj = (Integer) request.getAttribute("totalDoctors");
    Integer totalAppointmentsObj = (Integer) request.getAttribute("totalAppointments");
    Integer totalBillsObj = (Integer) request.getAttribute("totalBills");
    int totalPatients = totalPatientsObj != null ? totalPatientsObj : 0;
    int totalDoctors = totalDoctorsObj != null ? totalDoctorsObj : 0;
    int totalAppointments = totalAppointmentsObj != null ? totalAppointmentsObj : 0;
    int totalBills = totalBillsObj != null ? totalBillsObj : 0;
%>
<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<%@ include file="/WEB-INF/jspf/messages.jspf" %>

<div class="row g-3">
    <div class="col-md-6 col-xl-3">
        <div class="metric-card">
            <div class="metric-label">Total Patients</div>
            <div class="metric-value"><%= totalPatients %></div>
            <div class="metric-accent">Registered patient records</div>
        </div>
    </div>
    <div class="col-md-6 col-xl-3">
        <div class="metric-card">
            <div class="metric-label">Total Doctors</div>
            <div class="metric-value"><%= totalDoctors %></div>
            <div class="metric-accent">Available hospital doctors</div>
        </div>
    </div>
    <div class="col-md-6 col-xl-3">
        <div class="metric-card">
            <div class="metric-label">Total Appointments</div>
            <div class="metric-value"><%= totalAppointments %></div>
            <div class="metric-accent">Booking and follow-up visits</div>
        </div>
    </div>
    <div class="col-md-6 col-xl-3">
        <div class="metric-card">
            <div class="metric-label">Total Bills</div>
            <div class="metric-value"><%= totalBills %></div>
            <div class="metric-accent">Billing history entries</div>
        </div>
    </div>
</div>

<div class="row g-3 mt-1">
    <div class="col-lg-8">
        <div class="surface-card h-100">
            <h2 class="h5 mb-3">Quick Actions</h2>
            <div class="row g-3">
                <div class="col-md-6">
                    <div class="p-3 rounded-4 border bg-light h-100">
                        <div class="fw-semibold mb-1">Manage patients</div>
                        <p class="text-muted mb-3">Add new admissions, update demographics, and track patient details.</p>
                        <a class="btn btn-brand btn-sm" href="<%= request.getContextPath() %>/patients">Open Patients</a>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="p-3 rounded-4 border bg-light h-100">
                        <div class="fw-semibold mb-1">Schedule appointments</div>
                        <p class="text-muted mb-3">Book visits, update statuses, and cancel appointments when needed.</p>
                        <a class="btn btn-brand btn-sm" href="<%= request.getContextPath() %>/appointments">Open Appointments</a>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="p-3 rounded-4 border bg-light h-100">
                        <div class="fw-semibold mb-1">Medical records</div>
                        <p class="text-muted mb-3">Store diagnosis, prescription, treatment, and doctor notes.</p>
                        <a class="btn btn-brand btn-sm" href="<%= request.getContextPath() %>/medical-records">Open Records</a>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="p-3 rounded-4 border bg-light h-100">
                        <div class="fw-semibold mb-1">Billing</div>
                        <p class="text-muted mb-3">Generate bills with consultation, medicine, and lab charges.</p>
                        <a class="btn btn-brand btn-sm" href="<%= request.getContextPath() %>/billing">Open Billing</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="col-lg-4">
        <div class="surface-card h-100">
            <h2 class="h5 mb-3">System Summary</h2>
            <div class="d-grid gap-2">
                <div class="d-flex justify-content-between border-bottom pb-2"><span>Logged in as</span><strong><%= currentUser != null ? currentUser.getUsername() : "Guest" %></strong></div>
                <div class="d-flex justify-content-between border-bottom pb-2"><span>Role</span><strong><%= currentUser != null ? currentUser.getRole() : "N/A" %></strong></div>
                <div class="d-flex justify-content-between border-bottom pb-2"><span>Database</span><strong>hospital_db</strong></div>
                <div class="d-flex justify-content-between"><span>Server</span><strong>Apache Tomcat</strong></div>
            </div>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
