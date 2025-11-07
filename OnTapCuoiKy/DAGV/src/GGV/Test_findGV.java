package GGV;

import java.util.Scanner;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test_findGV {

    // Phương thức tĩnh dogetGV
    public static void dogetGV(String donVi, int soCT) {
        XLGV xl = new XLGV(); 
        xl.getCon(); // Kết nối cơ sở dữ liệu

        // Hiển thị tiêu đề
        System.out.println("Danh sach giang vien:");
        System.out.printf("%-10s %-10s %-10s %-10s %-10s %-20s\n", "MaDD", "Hoten", "Donvi", "GT", "Soct", "XetThuong");

        // Lấy dữ liệu từ cơ sở dữ liệu
        try {
            ResultSet rs = xl.getGV(donVi, soCT);
            while (rs != null && rs.next()) {
                // Lấy dữ liệu từ ResultSet
                String maDD = rs.getString("MaDD");
                String hoTen = rs.getString("Hoten");
                String gioiTinh = rs.getString("GT");
                String donViResult = rs.getString("Donvi");
                int soCongTrinh = rs.getInt("Soct");

                // Sử dụng lớp Giangvien và gọi hàm xetThuong
                Giangvien gv = new Giangvien(maDD, hoTen, gioiTinh, donViResult, soCongTrinh);
                String xetThuong = gv.Xetthuong();

                // Hiển thị kết quả
                System.out.printf("%-10s %-10s %-10s %-10s %-10d %-20s\n", maDD, hoTen, donViResult, gioiTinh, soCongTrinh, xetThuong);
            }
        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập thông tin từ bàn phím
        System.out.print("Nhap don vi cong tac: ");
        String donVi = sc.nextLine();
        System.out.print("Nhap so cong trinh: ");
        int soCT = sc.nextInt();

        // Gọi phương thức dogetGV
        dogetGV(donVi, soCT);

        sc.close(); // Đóng scanner sau khi sử dụng
    }
}
