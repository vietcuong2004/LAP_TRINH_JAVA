    package abc;

    import QLCB.*;
    import java.sql.*;

    public class ProjectQLCB {

        public static void main(String[] args) {
            QLCB test = new QLCB();
            test.getCon();

            // Thông tin truy vấn
            String query = "SELECT * FROM [QLCB].[dbo].[tbCanBo]";

            try {
                // Kết nối lại
                Connection connection = DriverManager.getConnection(test.str, "sa", "123456");
                PreparedStatement stmt = connection.prepareStatement(query);
                ResultSet rs = stmt.executeQuery();

                // Hiển thị kết quả
                System.out.printf("%-10s %-20s %-10s %-30s %-10s\n", "SoTK", "HoTen", "GT", "Diachi", "Luong");
                System.out.println("---------------------------------------------------------------------------------");

                while (rs.next()) {
                    int soTK = rs.getInt("SoTK");
                    String hoTen = rs.getString("HoTen");
                    String gioiTinh = rs.getString("GT");
                    String diaChi = rs.getString("Diachi");
                    double luong = rs.getDouble("Luong");

                    System.out.printf("%-10d %-20s %-10s %-30s %-10.2f\n", soTK, hoTen, gioiTinh, diaChi, luong);
                }

                // Đóng kết nối
                rs.close();
                stmt.close();
                connection.close();

            } catch (SQLException e) {
                System.out.println("Lỗi khi truy vấn: " + e.getMessage());
            }
        }
    }
