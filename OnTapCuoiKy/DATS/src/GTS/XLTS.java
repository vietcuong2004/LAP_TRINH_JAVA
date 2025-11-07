package GTS;

import java.sql.*;

/**
 *
 * @author ADMIN
 */

public class XLTS implements IThisinh {

    private String str = "jdbc:sqlserver://localhost:1433;databaseName=DLTS;encrypt=false";
    private Connection conn = null;

    //Tạo kết nối SQL
    @Override
    public void getCon() {
       if (conn == null){
        try {
            conn = DriverManager.getConnection(str, "sa", "123456");
            System.out.println("Connection Successfully");
        } catch (SQLException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
    }

    //Lấy thông tin thí sinh:
    @Override
    public ResultSet getTS() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("select * from tbThisinh");
            return rs;
        } catch (SQLException e) {
            return null;
        }
    }

    ;
    
    //Thêm thí sinh:
    @Override
    public boolean insertTS(String soBD, String hoTen, String gioiTinh, String nganhH, Double tongDiem) {
        getCon();
        try {
            Statement st = conn.createStatement();
            String query = "insert into tbThisinh(SoBD,Hoten,GT,NganhH,TongD) values ('" + soBD + "', '" + hoTen + "', '" + gioiTinh + "' , '" + nganhH + "' , " + tongDiem + ")";
            return st.executeUpdate(query) > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    //Xóa thí sinh:
    public boolean deleteTS(String SoBD) {
        getCon();
        try {
            Statement st = conn.createStatement();
            String query = "delete from tbThiSinh where SoBD = '" + SoBD + "' ";
            return st.executeUpdate(query) > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    //Sửa thí sinh:
    public boolean updateTS(String soBD, String hoTen, String gioiTinh, String nganhH, Double tongDiem) {
        getCon();
        try {
            Statement st = conn.createStatement();
            String query = "update tbThisinh set SoBD = '" + soBD + "' , Hoten = '" + hoTen + "', GT = '" + gioiTinh + "', NganhH = '" + nganhH + "', TongD = '" + tongDiem + "' where SoBD = '" + soBD + "' ";
            return st.executeUpdate(query) > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    //Tìm kiếm thí sinh theo số báo danh (tương tự hàm getTS như nhưng có thêm tham số truyền vào):
    public ResultSet findTS(String SoBD) {
        getCon(); // Đảm bảo kết nối được tạo
        try {
//            Statement st = conn.createStatement();
//            String query = "SELECT * FROM tbThisinh WHERE SoBD = '" + SoBD + "'";
//            return st.executeQuery(query); // Trả về ResultSet chứa dữ liệu
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM tbThisinh WHERE SoBD = '" + SoBD + "'");
            return rs;
        } 
        catch (SQLException e) {
            System.out.println("Error in findTS: " + e.getMessage());
            return null; // Trả về null nếu xảy ra lỗi
        }
    }


}
