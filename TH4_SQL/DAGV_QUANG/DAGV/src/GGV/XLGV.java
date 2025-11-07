/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GGV;

/**
 *
 * @author Admin
 */
import java.sql.*;

public class XLGV {

    private String str = "jdbc:sqlserver://localhost:1433;databaseName=DLGV;encrypt=false";
    private Connection conn = null;

    public void getCon() {
        try {
            conn = DriverManager.getConnection(str, "sa", "Quang12345@");
            System.out.println("Connect succses");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public ResultSet getGV(String donVi, int soCT) {
        try {
            Statement st = conn.createStatement();
            ResultSet rs= st.executeQuery("select * from tbGiangvien where  DonVi like N'%"+donVi+"%' and Soct="+soCT+"");
            return rs;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
    
    public ResultSet getAllData(){
        try{
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery("select * from tbGiangVien");
            return rs;
        }
        catch (SQLException ex){
        System.out.println("Error: "+ ex.getMessage());
        return null;
    }
    }
    
}
