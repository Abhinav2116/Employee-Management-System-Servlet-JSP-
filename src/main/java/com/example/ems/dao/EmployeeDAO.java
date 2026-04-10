package com.example.ems.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.example.ems.model.Employee;
import com.example.ems.util.DBConnection;

public class EmployeeDAO {

    private String mapSortField(String sortField){
        if("salary".equalsIgnoreCase(sortField)) return "salary";
        return "name";
    }

    public List<Employee> getEmployees(int page, int size, String search, String sortField, String sortDir){
        List<Employee> list = new ArrayList<>();
        int offset = (page-1)*size;
        String col = mapSortField(sortField);
        String dir = "desc".equalsIgnoreCase(sortDir) ? "DESC" : "ASC";

        String sql = "SELECT * FROM employee WHERE name LIKE ? OR department LIKE ? ORDER BY "+col+" "+dir+" LIMIT ? OFFSET ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            String q = "%"+(search==null?"":search)+"%";
            ps.setString(1,q);
            ps.setString(2,q);
            ps.setInt(3,size);
            ps.setInt(4,offset);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Employee e = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getString("phone"),
                        rs.getString("photo")
                    );
                    list.add(e);
                }
            }
        }catch(Exception e){
            throw new RuntimeException("Error fetching employees", e);
        }
        return list;
    }

    public int countEmployees(String search){
        String sql = "SELECT COUNT(*) FROM employee WHERE name LIKE ? OR department LIKE ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            String q = "%"+(search==null?"":search)+"%";
            ps.setString(1,q);
            ps.setString(2,q);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()) return rs.getInt(1);
            }
        }catch(Exception e){
            throw new RuntimeException("Error counting employees", e);
        }
        return 0;
    }

    public boolean addEmployee(Employee e){
        String sql = "INSERT INTO employee(name,email,department,salary,phone,photo) VALUES(?,?,?,?,?,?)";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,e.getName());
            ps.setString(2,e.getEmail());
            ps.setString(3,e.getDepartment());
            ps.setDouble(4,e.getSalary());
            ps.setString(5,e.getPhone());
            ps.setString(6,e.getPhoto());
            return ps.executeUpdate()>0;
        }catch(Exception ex){
            throw new RuntimeException("Error adding employee", ex);
        }
    }

    public Employee getEmployeeById(int id){
        String sql = "SELECT * FROM employee WHERE id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getString("phone"),
                        rs.getString("photo")
                    );
                }
            }
        }catch(Exception e){
            throw new RuntimeException("Error fetching employees", e);
        }
        return null;
    }

    public static boolean updateEmployee(Employee e){
        String sql = "UPDATE employee SET name=?,email=?,department=?,salary=?,phone=?,photo=? WHERE id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,e.getName());
            ps.setString(2,e.getEmail());
            ps.setString(3,e.getDepartment());
            ps.setDouble(4,e.getSalary());
            ps.setString(5,e.getPhone());
            ps.setString(6,e.getPhoto());
            ps.setInt(7,e.getId());
            return ps.executeUpdate()>0;
        }catch(Exception ex){
            throw new RuntimeException("Error updating employee", ex);
        }
    }

    public boolean deleteEmployee(int id){
        String sql = "DELETE FROM employee WHERE id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            return ps.executeUpdate()>0;
        }catch(Exception e){
            throw new RuntimeException("Error deleting employee", e);
        }
    }

    public List<Employee> getAllForExport(String search, String sortField, String sortDir){
        List<Employee> list = new ArrayList<>();
        String col = mapSortField(sortField);
        String dir = "desc".equalsIgnoreCase(sortDir) ? "DESC" : "ASC";
        String sql = "SELECT * FROM employee WHERE name LIKE ? OR department LIKE ? ORDER BY " + col + " " + dir;
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            String q = "%" + (search == null ? "" : search) + "%";
            ps.setString(1,q);
            ps.setString(2,q);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Employee e = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getString("phone"),
                        rs.getString("photo")
                    );
                    list.add(e);
                }
            }
        }catch(Exception e){
            throw new RuntimeException("Error exporting employees", e);
        }
        return list;
    }
}
