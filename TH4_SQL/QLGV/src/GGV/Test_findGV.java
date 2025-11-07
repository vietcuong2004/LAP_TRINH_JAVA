package GGV;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Admin
 */
public class Test_findGV {
    public static List<Giangvien> dogetGV(String donVi,int soCT){
        XLGV xl=new XLGV();
        xl.getCon();
        ResultSet rs= xl.getGV(donVi,soCT);
        List<Giangvien> gvList=new ArrayList<>();
        try {
          
            while(rs.next()){
                String maDD=rs.getString("MaDD"); //Tìm theo tên cột 
                String hoTen=rs.getString(2); //Tìm theo số thứ tự cột
                String GT=rs.getString(3);
                String dv=rs.getString(4);
                int soCt =rs.getInt(5);
                Giangvien gv=new Giangvien(dv,soCT,maDD,hoTen,GT);
                gvList.add(gv);
                String KhenThuong = gv.Xetthuong();
                System.out.println(maDD + "\t" + hoTen + "\t" + GT + "\t" + dv +"\t" + soCt + "\t" + KhenThuong);
            }//? ? 
        } 
        catch (SQLException ex) {
        }
                    
        return gvList;

    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.print("Nhap don vi: ");
        String dv=scan.nextLine();
        System.out.print("Nhap so cong trinh: ");
        int soCt=scan.nextInt();
        dogetGV(dv, soCt);
    }
}

