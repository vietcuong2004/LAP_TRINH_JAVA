package GGV;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class GUI_QLGV extends JFrame {
    // Kết nối đến cơ sở dữ liệu để load data
    private XLGV xl = new XLGV();
    private DefaultTableModel tableModel;

    public GUI_QLGV() {
        setSize(1000, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // Khởi tạo giao diện
        JLabel lbMaDD = new JLabel("Mã DD: ");
        lbMaDD.setBounds(10, 10, 100, 30);
        add(lbMaDD);
        JTextField txtMaDD = new JTextField();
        txtMaDD.setBounds(70, 10, 200, 30);
        add(txtMaDD);

        JLabel lbHoTen = new JLabel("Họ tên: ");
        lbHoTen.setBounds(10, 50, 100, 30);
        add(lbHoTen);
        JTextField txtHoTen = new JTextField();
        txtHoTen.setBounds(70, 50, 200, 30);
        add(txtHoTen);

        JLabel lbGioiTinh = new JLabel("Giới Tính: ");
        lbGioiTinh.setBounds(10, 90, 200, 30);
        add(lbGioiTinh);

        String[] Gender = {"Nam", "Nu"};
        JComboBox<String> cbGioiTinh = new JComboBox<>(Gender);
        cbGioiTinh.setBounds(70, 90, 200, 30);
        cbGioiTinh.setBackground(Color.white);
        add(cbGioiTinh);

        JLabel lbDonVi = new JLabel("Đơn Vị: ");
        lbDonVi.setBounds(10, 130, 100, 30);
        add(lbDonVi);
        JTextField txtDonVi = new JTextField();
        txtDonVi.setBounds(70, 130, 200, 30);
        add(txtDonVi);

        JLabel lbSoCT = new JLabel("Số CT: ");
        lbSoCT.setBounds(10, 170, 100, 30);
        add(lbSoCT);
        JTextField txtSoCT = new JTextField();
        txtSoCT.setBounds(70, 170, 200, 30);
        add(txtSoCT);
        
        //Buttons:
        JButton btnThem = new JButton("Thêm");
        btnThem.setBounds(10, 210, 70, 30);
        add(btnThem);

        JButton btnSua = new JButton("Sửa");
        btnSua.setBounds(80, 210, 70, 30);
        add(btnSua);

        JButton btnXoa = new JButton("Xóa");
        btnXoa.setBounds(150, 210, 70, 30);
        add(btnXoa);

        String[] columns = {"MaDD", "HoTen", "GioiTinh", "DonVi", "SoCT"};
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(columns);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(300, 10, 550, 300);
        add(scrollPane);

        xl.getCon(); // Đảm bảo kết nối được khởi tạo
        setVisible(true);
        
        //Sự kiện nút thêm:
        btnThem.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String maDD = txtMaDD.getText();
                String hoTen = txtHoTen.getText();
                String gioiTinh =(String) cbGioiTinh.getSelectedItem();
                int soCT = Integer.parseInt(txtSoCT.getText());
                if (xl.insertGV(maDD, hoTen, gioiTinh, hoTen, soCT)){
                    loadTableData();
                    JOptionPane.showMessageDialog(null, "Thêm thành công!");
                }
                else{
                    JOptionPane.showMessageDialog(null, "Thêm thất bại!");
                }
            }
        });
        
        //Sự kiện nút sửa:
        btnSua.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String maDD = txtMaDD.getText();
                String hoTen = txtHoTen.getText();
                String gioiTinh =(String) cbGioiTinh.getSelectedItem();
                int soCT = Integer.parseInt(txtSoCT.getText());
                if (xl.updateGV(maDD, hoTen, gioiTinh, hoTen, soCT)){
                    loadTableData();
                    JOptionPane.showMessageDialog(null, "Sửa thành công!");
                }
                else{
                    JOptionPane.showMessageDialog(null, "Sửa thất bại!");
                }
            }
        });
        

        //Sự kiện nút xóa:
        btnXoa.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String maDD = txtMaDD.getText();
                if(xl.deleteGV(maDD)){
                    loadTableData();
                    JOptionPane.showMessageDialog(null, "Xóa thành công!");
                }
                else{
                    JOptionPane.showMessageDialog(null, "Xóa thất bại!");
                }
            }
            
        });
    }
    
    //Load dữ liệu từ database lên bảng:
    private void loadTableData() {
        ResultSet rs = xl.getAllGV(); // Lấy tất cả giảng viên
        try {
            tableModel.setRowCount(0); // Xóa dữ liệu cũ
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getString(1), 
                    rs.getString(2), 
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5)
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi đọc dữ liệu: " + e.getMessage());
        }
    }

    
    public static void main(String[] args) {
        GUI_QLGV gui = new GUI_QLGV();
        gui.loadTableData();
    }
}
