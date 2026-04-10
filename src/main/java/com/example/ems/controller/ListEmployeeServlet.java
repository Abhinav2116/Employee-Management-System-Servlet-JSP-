package com.example.ems.controller;

import com.example.ems.dao.EmployeeDAO;
import com.example.ems.model.Employee;
import com.example.ems.service.EmployeeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/employees")
public class ListEmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("username") == null){
            response.sendRedirect("login.jsp");
            return;
        }

        int page = 1;
        int size = 5;
        String pageStr = request.getParameter("page");
        if(pageStr != null) page = Integer.parseInt(pageStr);

        String search = request.getParameter("search");
        String sortField = request.getParameter("sortField");
        String sortDir = request.getParameter("sortDir");

        EmployeeService service = new EmployeeService();
        List<Employee> employees = service.getEmployees(page, size, search, sortField, sortDir);
        int total = service.countEmployees(search);
        int totalPages = (int)Math.ceil(total*1.0/size);

        request.setAttribute("employees", employees);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("search", search);
        request.setAttribute("sortField", sortField);
        request.setAttribute("sortDir", sortDir);

        request.getRequestDispatcher("employee-list.jsp").forward(request, response);
    }
}
