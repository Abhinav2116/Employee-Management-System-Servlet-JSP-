package com.example.ems.controller;

import com.example.ems.dao.EmployeeDAO;
import com.example.ems.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/editEmployee")
public class EditEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handles GET requests (when clicking Edit link)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String idStr = request.getParameter("id");
            if(idStr == null || idStr.trim().isEmpty()) {
                request.setAttribute("error", "Employee ID is required");
                request.getRequestDispatcher("employees").forward(request, response);
                return;
            }

            int id = Integer.parseInt(idStr);
            Employee emp = new EmployeeDAO().getEmployeeById(id);
            
            if(emp == null) {
                request.setAttribute("error", "Employee not found with ID: " + id);
                request.getRequestDispatcher("employees").forward(request, response);
                return;
            }

            request.setAttribute("employee", emp);
            request.getRequestDispatcher("edit-employee.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid employee ID format");
            request.getRequestDispatcher("employees").forward(request, response);
        }
    }

    // FIX: Add doPost method to handle form submissions
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // If someone accidentally POSTs to editEmployee, redirect to GET
        doGet(request, response);
    }
}