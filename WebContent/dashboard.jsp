<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="com.donationplatform.model.User" %>

<%
    // Session check (security)
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
</head>
<body>

    <!-- Flash Message (Innovation Feature) -->
    <%
        String message = (String) session.getAttribute("message");
        if (message != null) {
    %>
        <p style="color: green;"><strong><%= message %></strong></p>
    <%
            session.removeAttribute("message"); // show once
        }
    %>

    <h2>Welcome, <%= user.getFullName() %>!</h2>

    <p><strong>Username:</strong> <%= user.getUsername() %></p>
    <p><strong>Email:</strong> <%= user.getEmail() %></p>
    <p><strong>Role:</strong> <%= user.getRole() %></p>

    <br>

    <!-- Logout -->
    <a href="logout">Logout</a>

</body>
</html>
