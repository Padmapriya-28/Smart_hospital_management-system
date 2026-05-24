<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.hospital.model.User" %>
<%
    User currentUser = (User) session.getAttribute("loggedUser");
    if (currentUser != null) {
        response.sendRedirect(request.getContextPath() + "/dashboard");
        return;
    }
    response.sendRedirect(request.getContextPath() + "/login.jsp");
%>
