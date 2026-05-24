<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    if (currentUser != null) {
        response.sendRedirect(request.getContextPath() + "/dashboard");
        return;
    }

    String flashMessage = (String) session.getAttribute("flashMessage");
    String flashType = (String) session.getAttribute("flashType");
    if (flashMessage != null) {
        session.removeAttribute("flashMessage");
        session.removeAttribute("flashType");
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login | Hospital Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body class="auth-page">
    <div class="auth-card">
        <div class="auth-header">
            <h1 class="h4 mb-1">Hospital Management System</h1>
            <p class="mb-0 opacity-75">Sign in to manage hospital records</p>
        </div>
        <div class="auth-body">
            <% if (flashMessage != null) { %>
            <div class="alert alert-<%= flashType != null ? flashType : "info" %>"><%= flashMessage %></div>
            <% } %>

            <form action="<%= request.getContextPath() %>/login" method="post" class="vstack gap-3">
                <div>
                    <label class="form-label">Username</label>
                    <input type="text" class="form-control" name="username" placeholder="Enter username" required>
                </div>
                <div>
                    <label class="form-label">Password</label>
                    <input type="password" class="form-control" name="password" placeholder="Enter password" required>
                </div>
                <button type="submit" class="btn btn-brand w-100 py-2">Login</button>
            </form>

            <div class="mt-4 p-3 rounded-3 bg-light border">
                <div class="fw-semibold mb-1">Demo credentials</div>
                <div>Username: <strong>admin</strong></div>
                <div>Password: <strong>admin123</strong></div>
            </div>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
