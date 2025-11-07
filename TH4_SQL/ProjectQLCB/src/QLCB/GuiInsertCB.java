package QLCB;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GuiInsertCB extends JFrame {
    private JTextField txtSoTK, txtHoten, txtGT, txtDiachi, txtLuong;
    private JButton btnInsert, btnUpdate, btnDelete;

    public GuiInsertCB() {
        setTitle("Quản Lý Cán Bộ");
        setLayout(null);
        setLocation(600, 300);
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels và TextFields
        JLabel lblSoTK = new JLabel("Số Tài Khoản:");
        lblSoTK.setBounds(20, 30, 100, 25);
        add(lblSoTK);
        txtSoTK = new JTextField();
        txtSoTK.setBounds(130, 30, 200, 25);
        add(txtSoTK);

        JLabel lblHoten = new JLabel("Họ Tên:");
        lblHoten.setBounds(20, 70, 100, 25);
        add(lblHoten);
        txtHoten = new JTextField();
        txtHoten.setBounds(130, 70, 200, 25);
        add(txtHoten);

        JLabel lblGT = new JLabel("Giới Tính:");
        lblGT.setBounds(20, 110, 100, 25);
        add(lblGT);
        txtGT = new JTextField();
        txtGT.setBounds(130, 110, 200, 25);
        add(txtGT);

        JLabel lblDiachi = new JLabel("Địa Chỉ:");
        lblDiachi.setBounds(20, 150, 100, 25);
        add(lblDiachi);
        txtDiachi = new JTextField();
        txtDiachi.setBounds(130, 150, 200, 25);
        add(txtDiachi);

        JLabel lblLuong = new JLabel("Lương:");
        lblLuong.setBounds(20, 190, 100, 25);
        add(lblLuong);
        txtLuong = new JTextField();
        txtLuong.setBounds(130, 190, 200, 25);
        add(txtLuong);

        // Nút Thêm
        btnInsert = new JButton("Thêm");
        btnInsert.setBounds(20, 240, 80, 30);
        add(btnInsert);

        // Nút Sửa
        btnUpdate = new JButton("Sửa");
        btnUpdate.setBounds(130, 240, 80, 30);
        add(btnUpdate);

        // Nút Xóa
        btnDelete = new JButton("Xóa");
        btnDelete.setBounds(240, 240, 80, 30);
        add(btnDelete);

        // Sự kiện Thêm Cán Bộ
        btnInsert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                QLCB qlcb = new QLCB();
                String SoTK = txtSoTK.getText();
                String Hoten = txtHoten.getText();
                String GT = txtGT.getText();
                String Diachi = txtDiachi.getText();
                double Luong = Double.parseDouble(txtLuong.getText());

                Canbo cb = new Canbo(SoTK, Hoten, GT, Diachi, Luong);
                qlcb.insertCB(cb);
            }
        });

        // Sự kiện Sửa Cán Bộ
        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                QLCB qlcb = new QLCB();
                String SoTK = txtSoTK.getText();
                String Hoten = txtHoten.getText();
                String GT = txtGT.getText();
                String Diachi = txtDiachi.getText();
                double Luong = Double.parseDouble(txtLuong.getText());

                Canbo cb = new Canbo(SoTK, Hoten, GT, Diachi, Luong);
                qlcb.updateCB(cb);  // Gọi hàm updateCB để sửa cán bộ
            }
        });

        // Sự kiện Xóa Cán Bộ
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                QLCB qlcb = new QLCB();
                String SoTK = txtSoTK.getText();  // Chỉ cần số tài khoản để xóa

                qlcb.deleteCB(SoTK);  // Gọi hàm deleteCB để xóa cán bộ
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        GuiInsertCB guiInsertCB = new GuiInsertCB();
    }
}
