package com.example.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.example.ems.util.DBConnection;

public class AdminDAO {
    public boolean validate(String username, String password){
        String sql = "SELECT password FROM admin WHERE username=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    String dbPass = rs.getString("password");
                    return dbPass.equals(password);
                }
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
