package com.mycompany.th3_gui;
import javax.swing.JDialog;

public class DemoJDialog extends JDialog{
    public DemoJDialog() {
        setTitle("Demo Dialog"); //Tiêu đề của hộp thoại Dialog
        setDefaultCloseOperation (DISPOSE_ON_CLOSE); //Đóng hộp thoại
        setSize(300, 200);
        setResizable(false);
        // Các thuộc tính khác
    }
    public static void main(String[] args) {
        new DemoJDialog().setVisible(true);
    }
}