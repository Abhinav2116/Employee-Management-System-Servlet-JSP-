package com.example.ems.controller;

import com.example.ems.dao.EmployeeDAO;
import com.example.ems.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;

@WebServlet("/updateEmployee")
@MultipartConfig
public class UpdateEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handles POST requests (form submission)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String idStr = request.getParameter("id");
            if(idStr == null || idStr.trim().isEmpty()) {
                response.sendRedirect("employees?error=Employee+ID+missing");
                return;
            }

            int id = Integer.parseInt(idStr);
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String department = request.getParameter("department");
            String salaryStr = request.getParameter("salary");
            String phone = request.getParameter("phone");

            double salary = 0;
            try {
                salary = Double.parseDouble(salaryStr);
            } catch (NumberFormatException e) {
                // Handle error
            }

            // Handle file upload
            Part part = request.getPart("photo");

         // Step 1: Get old employee data
         EmployeeDAO dao = new EmployeeDAO();
         Employee existingEmp = dao.getEmployeeById(id);

         String fileName = existingEmp.getPhoto(); // default = old photo

         // Step 2: If new file uploaded → replace
         if(part != null && part.getSize() > 0) {
             fileName = System.currentTimeMillis() + "_" + part.getSubmittedFileName();

             String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
             File uploadDir = new File(uploadPath);
             if(!uploadDir.exists()) uploadDir.mkdir();

             part.write(uploadPath + File.separator + fileName);
         }

            Employee emp = new Employee(id, name, email, department, salary, phone, fileName);
            new EmployeeDAO().updateEmployee(emp);

            response.sendRedirect("employees?success=Employee+updated");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("employees?error=Update+failed");
        }
    }

    // FIX: Add doGet method - redirect to employee list if someone tries to GET this URL
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("employees");
    }
}