/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMIN
 */

import java.sql.*;

public class LibararyDAO {
    private String str = "jdbc:sqlserver://localhost=1433;databaseName = QLSach; encrypt = false";
    Connection conn = null;

    public void getConn(){
        try{
            conn = DriverManager.getConnection(str,"sa","123456");
            System.out.println("Connection Successfully");
        }
        catch(SQLException e){
            System.out.println("Error: " + e.getMessage());
        }
        
        
    }
    
}
