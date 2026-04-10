package com.example.ems.controller;

import com.example.ems.dao.EmployeeDAO;
import com.example.ems.model.Employee;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/export-csv")
public class ExportCSVServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String search = request.getParameter("search");
        String sortField = request.getParameter("sortField");
        String sortDir = request.getParameter("sortDir");

        EmployeeDAO dao = new EmployeeDAO();
        List<Employee> employees = dao.getAllForExport(search, sortField, sortDir);

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"employees.csv\"");
        PrintWriter out = response.getWriter();

        out.println("ID,Name,Email,Department,Salary,Phone");

        for(Employee e : employees){
            out.println(e.getId() + "," + e.getName() + "," + e.getEmail() + "," + e.getDepartment() + "," + e.getSalary() + "," + e.getPhone());
        }
        out.flush();
        out.close();
    }
}
