package GGV;

import java.sql.*;

public class XLGV {
    private String str = "jdbc:sqlserver://localhost:1433;databaseName=DLGV;encrypt=false";
    private Connection conn = null;
    
    //Kết nối SQL:
    public void getCon(){
        try{
            conn = DriverManager.getConnection(str,"sa","123456");
            System.out.println("Connection Successfully");     
        }
        catch(SQLException e){
            System.out.println("Fail");
        }
    }
    
    //Lấy thông tin giảng viên theo Donvi và Soct:
    public ResultSet getGV(String donVi, int SoCT){
        try{
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("Select * from tbGiangvien Where Donvi like '%"+donVi+"' and Soct = "+SoCT+" ");
            return rs;
        }
        catch(SQLException e){
            System.out.println("Error");
            return null;
        }
    }
    
    //Lấy thông tin tất cả giảng viên:
    public ResultSet getAllGV(){
        try{
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("Select * from tbGiangvien");
            return rs;
        }
        catch(SQLException e){
            System.out.println("Error");
            return null;
        }
    }
    
    
}