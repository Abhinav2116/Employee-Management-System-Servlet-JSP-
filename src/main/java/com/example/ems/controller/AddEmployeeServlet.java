package com.example.ems.controller;

import com.example.ems.dao.EmployeeDAO;
import com.example.ems.model.Employee;
import com.example.ems.service.EmployeeService;

import javax.servlet.*;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;

@WebServlet("/add-employee")
@MultipartConfig(fileSizeThreshold = 1024*1024*2, maxFileSize = 1024*1024*10, maxRequestSize = 1024*1024*50)
public class AddEmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("add-employee.jsp").forward(request,response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String dept = request.getParameter("department");
        double salary = 0;
        try {
            salary = Double.parseDouble(request.getParameter("salary"));
        } catch(Exception e){
            request.setAttribute("error","Invalid salary input");
            request.getRequestDispatcher("add-employee.jsp").forward(request,response);
            return;
        }
        String phone = request.getParameter("phone");

        Part filePart = request.getPart("photo");
        String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
        File uploadDir = new File(uploadPath);
        if(!uploadDir.exists()) uploadDir.mkdir();
        filePart.write(uploadPath + File.separator + fileName);

        Employee emp = new Employee(name,email,dept,salary,phone,fileName);
        EmployeeService service = new EmployeeService();
        service.addEmployee(emp);

        response.sendRedirect("employees");
    }
}