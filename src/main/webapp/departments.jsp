<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User,com.hospital.model.Department,java.util.List" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    String pageTitle = "Departments";
    String activeMenu = "departments";
    Department department = (Department) request.getAttribute("department");
    List<Department> departments = (List<Department>) request.getAttribute("departments");
%>
<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<%@ include file="/WEB-INF/jspf/messages.jspf" %>

<div class="surface-card">
    <h2 class="h5 mb-3"><%= department != null && department.getDepartmentId() > 0 ? "Update Department" : "Add Department" %></h2>
    <form method="post" action="<%= request.getContextPath() %>/departments" class="row g-3">
        <input type="hidden" name="departmentId" value="<%= department != null ? department.getDepartmentId() : 0 %>">
        <input type="hidden" name="action" value="save">
        <div class="col-md-5">
            <label class="form-label">Department Name</label>
            <input type="text" class="form-control" name="name" value="<%= department != null ? department.getName() : "" %>" required>
        </div>
        <div class="col-md-7">
            <label class="form-label">Description</label>
            <input type="text" class="form-control" name="description" value="<%= department != null ? department.getDescription() : "" %>">
        </div>
        <div class="col-12 d-flex gap-2">
            <button type="submit" class="btn btn-brand"><%= department != null && department.getDepartmentId() > 0 ? "Update Department" : "Save Department" %></button>
            <a href="<%= request.getContextPath() %>/departments" class="btn btn-outline-secondary">Clear</a>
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
                    <th>Description</th>
                    <th class="actions-cell">Actions</th>
                </tr>
            </thead>
            <tbody>
                <% if (departments != null && !departments.isEmpty()) { %>
                    <% for (Department item : departments) { %>
                    <tr>
                        <td><%= item.getDepartmentId() %></td>
                        <td><%= item.getName() %></td>
                        <td><%= item.getDescription() != null ? item.getDescription() : "" %></td>
                        <td class="actions-cell">
                            <a class="btn btn-sm btn-outline-primary" href="<%= request.getContextPath() %>/departments?editId=<%= item.getDepartmentId() %>">Edit</a>
                            <form method="post" action="<%= request.getContextPath() %>/departments" class="d-inline" onsubmit="return confirmDelete('Delete this department?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="departmentId" value="<%= item.getDepartmentId() %>">
                                <button class="btn btn-sm btn-outline-danger" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                <% } else { %>
                    <tr>
                        <td colspan="4" class="text-center text-muted py-4">No departments found.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
