package GBook;

import java.sql.*;

public class XLBook implements IBook {
    private String str = "jdbc:sqlserver://localhost:1433;databaseName=QLS;encrypt=false";
    private Connection conn = null;
    
    //getCon
    @Override
    public void getCon(){
        try{
            conn = DriverManager.getConnection(str,"sa","123456");
            System.out.println("Connection Succesfully");
        }
        catch(SQLException e){
            System.out.println("Failed" + e.getMessage());
        }
    }
    
    //getbyID
    @Override
    public ResultSet getbyID(String bookID){
        getCon();
        try{
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("Select * from tbBook where BookID = '"+bookID+"' ");
            return rs;
        }
        catch (SQLException ex) {
            return null;
        }
    }
    
    public ResultSet getAll(){
        getCon();
        try{
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("Select * from tbBook");
            return rs;
        }
        catch (SQLException ex) {
            return null;
        }
    }
    
    
    //updateBook:
    @Override
    public boolean updateBook(String BookID, String Title, String Author, String Genre, double Price){
        getCon();
        try{
            Statement st = conn.createStatement();
            String query = "Update tbBook set BookID = '"+BookID+"', Title = '"+Title+"', Author = '"+Author+"', Genre = '"+Genre+"', Price = '"+Price+"' where BookID = '"+BookID+"' ";
            return st.executeUpdate(query)>0;
        }
        catch(SQLException e){
            return false;
        }
    }
}
