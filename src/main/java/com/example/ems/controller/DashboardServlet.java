package com.example.ems.controller;

import com.example.ems.dao.EmployeeDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Session check
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("username") == null){
            response.sendRedirect("login.jsp");
            return;
        }

        EmployeeDAO dao = new EmployeeDAO();

        // Total employees
        int totalEmployees = dao.countEmployees(null);

        request.setAttribute("totalEmployees", totalEmployees);

        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}