package com.example.ems.model;

public class Employee {
    private int id;
    private String name, email, department, phone, photo;
    private double salary;

    public Employee() {}

    public Employee(int id, String name, String email, String department, double salary, String phone, String photo) {
        this.id = id; this.name = name; this.email = email;
        this.department = department; this.salary = salary; this.phone = phone; this.photo = photo;
    }

    public Employee(String name, String email, String department, double salary, String phone, String photo) {
        this.name = name; this.email = email; this.department = department;
        this.salary = salary; this.phone = phone; this.photo = photo;
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
}
