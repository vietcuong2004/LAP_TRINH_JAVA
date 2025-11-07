
package QLCB;
import java.sql.*;  

import QLCB.Canbo;
import java.util.logging.Level;
import java.util.logging.Logger;
      
public class QLCB implements ICanbo{
     private Connection cn;
    public String str = "jdbc:sqlserver://localhost:1433;encrypt=false";
    //jdbc:sqlserver
    @Override
    public void getCon(){
        try {
            Connection connection = DriverManager.getConnection(str,"sa","123456");
        } catch (SQLException ex) {
            System.out.println("lOI"+ ex.getMessage());
        }
        
    }
    @Override
    public void insertCB(Canbo cb) {
    String url = "jdbc:sqlserver://localhost:1433;encrypt=false;databaseName=QLCB";
    String user = "sa";
    String password = "123456";

    String sql = "INSERT INTO tbCanBo (SoTK, Hoten, GT, Diachi, Luong) VALUES (?, ?, ?, ?, ?)";

    Connection conn = null;
    PreparedStatement ps = null;

    try {
        // Bước 1: Tạo kết nối tới SQL Server
        conn = DriverManager.getConnection(url, user, password);

        // Bước 2: Chuẩn bị câu lệnh SQL
        ps = conn.prepareStatement(sql);
        ps.setString(1, cb.getSoTK());
        ps.setString(2, cb.getHoten());
        ps.setString(3, cb.getGT());
        ps.setString(4, cb.getDiachi());
        ps.setDouble(5, cb.getLuong());

        // Bước 3: Thực thi câu lệnh SQL
        int rowsAffected = ps.executeUpdate();

        if (rowsAffected > 0) {
            System.out.println("Thêm cán bộ thành công!");
        } else {
            System.out.println("Thêm cán bộ không thành công!");
        }
    } catch (SQLException e) {
        System.err.println("Lỗi khi chèn dữ liệu: " + e.getMessage());
        e.printStackTrace();
    } finally {
        // Bước 4: Đóng các tài nguyên
        try {
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            System.err.println("Lỗi khi đóng tài nguyên: " + ex.getMessage());
        }
    }
} 
  public void updateCB(Canbo cb) {
    String sql = "UPDATE [QLCB].[dbo].[tbCanBo] SET HoTen = ?, GT = ?, Diachi = ?, Luong = ? WHERE SoTK = ?";
    try (Connection con = DriverManager.getConnection(str, "sa", "123456");
         PreparedStatement ps = con.prepareStatement(sql)) {
        
        ps.setString(1, cb.getHoten());
        ps.setString(2, cb.getGT());
        ps.setString(3, cb.getDiachi());
        ps.setDouble(4, cb.getLuong());
        ps.setString(5, cb.getSoTK());

        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("Cập nhật thành công");
        } else {
            System.out.println("Cập nhật không thành công");
        }
    } catch (SQLException e) {
        System.out.println("Lỗi khi cập nhật: " + e.getMessage());
    }
}

    public void deleteCB(String soTK) {
    String sql = "DELETE FROM [QLCB].[dbo].[tbCanBo] WHERE SoTK = ?";
    try (Connection con = DriverManager.getConnection(str, "sa", "123456");
         PreparedStatement ps = con.prepareStatement(sql)) {
        
        ps.setString(1, soTK);

        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("Xóa thành công");
        } else {
            System.out.println("Xóa không thành công");
        }
    } catch (SQLException e) {
        System.out.println("Lỗi khi xóa: " + e.getMessage());
    }
}

    
    
 }


