package GGV;
import java.sql.*;

public class XLGV {
    private String str = "jdbc:sqlserver://localhost:1433;databaseName=DLGV;encrypt=false";
    private Connection conn = null;
    
    //Kết nối SQL: Tạo string kết nối --> tạo conn  
    public void getCon(){
        try{
            conn = DriverManager.getConnection(str,"sa","123456");
            System.out.println("Connection Successfully"); 
          
        }
        catch (SQLException e){
            System.out.println("Error " + e.getMessage());
        }
    }
    
    //Lấy thông tin của các giảng viên theo đơn vị và số công trình:
    public ResultSet getGV(String donVi, int soCT){
        try{
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("select * from tbGiangvien where Donvi like N'%" + donVi + "%' and Soct=" + soCT);
            return rs;
        }
        catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
        
    //Lấy thông tin của tất cả giảng viên:
    public ResultSet getAllGV(){
        try{
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("select * from tbGiangvien");
            return rs;
        }
        catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
    
    //Thêm giảng viên vào cơ sở dữ liệu:
    public boolean insertGV(String maDD, String hoTen, String gioiTinh, String donVi, int soCT){
        getCon(); //Mỗi lần thêm/sửa/xóa phải getCon() một lần
        try{
            Statement st = conn.createStatement();
            String query = "INSERT INTO tbGiangVien(MaDD,Hoten,GT,Donvi,SoCT) VALUES('"+maDD+"','"+hoTen+"', '"+gioiTinh+"' , '"+donVi+"' , "+soCT+")";
            return st.executeUpdate(query)>0;
        }
        catch (SQLException e){
            System.out.println("Eror: " + e.getMessage());
            return false;
        }
    }
    
    // Xóa giảng viên
    public boolean deleteGV(String maDD) {
        getCon();
        try {
            Statement st = conn.createStatement();
            String query = "DELETE FROM tbGiangvien WHERE MaDD = '" + maDD + "'";
            return st.executeUpdate(query) > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // Cập nhật thông tin giảng viên
    public boolean updateGV(String maDD, String hoTen, String gioiTinh, String donVi, int soCT) {
        getCon();
        try {
            Statement st = conn.createStatement();
            String query = "UPDATE tbGiangvien SET Hoten = N'" 
                           + hoTen + "', GT = N'" 
                           + gioiTinh + "', Donvi = N'" 
                           + donVi + "', Soct = " 
                           + soCT + " WHERE MaDD = '" 
                           + maDD + "'";
            return st.executeUpdate(query) > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
}
