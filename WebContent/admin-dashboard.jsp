<%@ page import="com.donationplatform.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"ADMIN".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<h2>Admin Dashboard</h2>

<form action="cause" method="post">
    <input name="title" placeholder="Cause Title" required><br>
    <textarea name="description" placeholder="Description" required></textarea><br>
    <input type="number" name="target" placeholder="Target Amount" required><br>
    <button type="submit">Add Cause</button>
</form>

<br>
<a href="logout">Logout</a>
