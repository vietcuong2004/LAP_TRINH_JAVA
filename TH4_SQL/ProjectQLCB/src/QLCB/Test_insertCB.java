/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QLCB;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Test_insertCB {
     public static void doInsertCB() {
        Scanner sc = new Scanner(System.in);
        QLCB qlcb = new QLCB();

        System.out.println("Nhap thong tin can bo:");
        System.out.print("STK: ");
        String SoTK = sc.nextLine();
        //sc.nextLine(); // Clear buffer

        System.out.print("Ho ten: ");
        String Hoten = sc.nextLine();

        System.out.print("Gioi tinh: ");
        String GT = sc.nextLine();

        System.out.print("Dia chi: ");
        String Diachi = sc.nextLine();

        System.out.print("Luong: ");
        double Luong = sc.nextDouble();

        // Tạo đối tượng Canbo  
        Canbo cb = new Canbo(SoTK, Hoten, GT, Diachi, Luong);

        // Gọi hàm insertCB
        qlcb.insertCB(cb);
    }
public static void doUpdateCB() {
        Scanner sc = new Scanner(System.in);
        QLCB qlcb = new QLCB();

     
        System.out.print("So tai khoan: ");
        String SoTK = sc.nextLine();

        System.out.print("Ho ten: ");
        String Hoten = sc.nextLine();

        System.out.print("Gioi tinh: ");
        String GT = sc.nextLine();

        System.out.print("Dia chi: ");
        String Diachi = sc.nextLine();

        System.out.print("Luong: ");
        double Luong = sc.nextDouble();

        // Tạo đối tượng Canbo
        Canbo cb = new Canbo(SoTK, Hoten, GT, Diachi, Luong);

        // Gọi hàm updateCB
        qlcb.updateCB(cb);
    }

    public static void doDeleteCB() {
        Scanner sc = new Scanner(System.in);
        QLCB qlcb = new QLCB();

        System.out.println("Nhap So tai khoan can xoa:");
        String SoTK = sc.nextLine();

        // Gọi hàm deleteCB
        qlcb.deleteCB(SoTK);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1: insert \n2: Update\n3:Delete\nNhap lua chon:");
        int luachon = sc.nextInt();
        if(luachon==1)doInsertCB();
        else if (luachon==2)doUpdateCB();
        else if (luachon==3)doDeleteCB();
        
    }
  
}
