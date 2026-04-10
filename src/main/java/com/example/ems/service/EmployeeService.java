package com.example.ems.service;

import java.util.List;

import com.example.ems.dao.EmployeeDAO;
import com.example.ems.model.Employee;

public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    public List<Employee> getEmployees(int page, int size, String search, String sortField, String sortDir){
        return dao.getEmployees(page, size, search, sortField, sortDir);
    }

    public int countEmployees(String search){
        return dao.countEmployees(search);
    }

    public boolean addEmployee(Employee emp){
        if(emp.getName() == null || emp.getName().isEmpty()){
            throw new RuntimeException("Name is required");
        }
        return dao.addEmployee(emp);
    }

    public Employee getEmployeeById(int id){
        return dao.getEmployeeById(id);
    }

    public boolean updateEmployee(Employee emp){
        return dao.updateEmployee(emp);
    }

    public boolean deleteEmployee(int id){
        return dao.deleteEmployee(id);
    }
}