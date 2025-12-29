package com.donationplatform.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.donationplatform.dao.CauseDAO;
import com.donationplatform.model.Cause;
import com.donationplatform.model.User;

@WebServlet("/cause")
public class CauseServlet extends HttpServlet {

    private CauseDAO causeDAO = new CauseDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        // Admin-only protection
        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.sendRedirect("login.jsp");
            return;
        }

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        double target = Double.parseDouble(request.getParameter("target"));

        Cause cause = new Cause();
        cause.setTitle(title);
        cause.setDescription(description);
        cause.setTargetAmount(target);

        causeDAO.addCause(cause, user.getId());

        response.sendRedirect("admin-dashboard.jsp");
    }
}
