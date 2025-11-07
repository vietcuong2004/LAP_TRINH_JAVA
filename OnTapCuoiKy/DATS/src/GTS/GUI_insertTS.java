package GTS;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class GUI_insertTS extends JFrame {

    private XLTS xl = new XLTS();
    private DefaultTableModel tableModel;

    //Load data từ database lên table:
    public void loadTableData() {
        ResultSet rs = xl.getTS(); // Lấy tất cả thí sinh
        try {
            tableModel.setRowCount(0); // Xóa dữ liệu cũ
            while (rs.next()) {
                // Lấy dữ liệu từ ResultSet
                String SoBD = rs.getString("SoBD");
                String Hoten = rs.getString("Hoten");
                String GT = rs.getString("GT");
                String NganhH = rs.getString("NganhH");
                Double TongD = rs.getDouble("TongD");

                // Tạo đối tượng Thisinh và sử dụng hàm Hocbong()
                Thisinh ts = new Thisinh(SoBD, Hoten, GT, NganhH, TongD);
                String HocBong = ts.Hocbong();
                
                // Thêm dữ liệu vào bảng, bao gồm cột "Học Bổng"
                tableModel.addRow(new Object[]{
                    SoBD,
                    Hoten,
                    GT,
                    NganhH,
                    TongD,
                    HocBong
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi đọc dữ liệu: " + e.getMessage());
        }
    }

    public GUI_insertTS() {
        //Khởi tạo giao diện:
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        //Jlabel, Jtextfield:
        JLabel lbSoBD = new JLabel("Số BD: ");
        lbSoBD.setBounds(10, 10, 100, 30);
        add(lbSoBD);
        JTextField txtSoBD = new JTextField();
        txtSoBD.setBounds(80, 10, 200, 30);
        add(txtSoBD);

        JLabel lbHoten = new JLabel("Họ tên: ");
        lbHoten.setBounds(10, 50, 100, 30);
        add(lbHoten);
        JTextField txtHoten = new JTextField();
        txtHoten.setBounds(80, 50, 200, 30);
        add(txtHoten);

        JLabel lbTongD = new JLabel("Tổng điểm: ");
        lbTongD.setBounds(10, 90, 100, 30);
        add(lbTongD);
        JTextField txtTongD = new JTextField();
        txtTongD.setBounds(80, 90, 200, 30);
        add(txtTongD);

        JLabel lbNganhHoc = new JLabel("Ngành học: ");
        lbNganhHoc.setBounds(10, 130, 100, 30);
        add(lbNganhHoc);

        JLabel lbGioiTinh = new JLabel("Giới tính: ");
        lbGioiTinh.setBounds(10, 170, 100, 30);
        add(lbGioiTinh);

        //JCombobox:
        String[] NganhHoc = {"TTNT", "CK", "CTT"};
        JComboBox<String> cbNganhHoc = new JComboBox<>(NganhHoc);
        cbNganhHoc.setBounds(80, 130, 200, 30);
        cbNganhHoc.setBackground(Color.white);
        add(cbNganhHoc);

        //JRadioButton:
        JRadioButton rbMale = new JRadioButton("Nam");
        rbMale.setBounds(80, 170, 50, 30);
        add(rbMale);

        JRadioButton rbFemale = new JRadioButton("Nữ");
        rbFemale.setBounds(150, 170, 50, 30);
        add(rbFemale);

        //Phải thêm các radio Button vào 1 Group thì tích mới chọn duy nhất 1 cái được:
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        //Buttons Thêm sửa xóa tìm kiếm:
        JButton btnThem = new JButton("Thêm");
        btnThem.setBounds(10, 210, 70, 30);
        add(btnThem);

        JButton btnSua = new JButton("Sửa");
        btnSua.setBounds(80, 210, 70, 30);
        add(btnSua);

        JButton btnXoa = new JButton("Xóa");
        btnXoa.setBounds(150, 210, 70, 30);
        add(btnXoa);

        JButton btnTimKiem = new JButton("Tìm kiếm");
        btnTimKiem.setBounds(220, 210, 100, 30);
        add(btnTimKiem);

        //Table:
        String[] Columns = {"SoBD", "HoTen", "GioiTinh", "NganhHoc", "TongDiem", "HocBong"};
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(Columns);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(350, 10, 550, 300);
        add(scrollPane);

        //luôn thêm 2 dòng này vào cuối để đảm bảo kết nối được tạo và frame được bật lên
        xl.getCon();
        setVisible(true);

        //Sự kiện nút thêm:
        btnThem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String soBD = txtSoBD.getText();
                String hoTen = txtHoten.getText();
                String gioiTinh = rbMale.isSelected() ? "Nam" : "Nu";
                String nganhHoc = (String) cbNganhHoc.getSelectedItem();
                double tongDiem = Double.parseDouble(txtTongD.getText());
                if (xl.insertTS(soBD, hoTen, gioiTinh, nganhHoc, tongDiem)) {
                    loadTableData();
                    JOptionPane.showMessageDialog(null, "Thêm thành công!");
                } else {
                    JOptionPane.showMessageDialog(null, "Thêm thất bại!");
                }
            }
        });

        //Sự kiện nút sửa:
        btnSua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String soBD = txtSoBD.getText();
                String hoTen = txtHoten.getText();
                //String gioiTinh = rbMale.isSelected() ? "Nam" : "Nu";
                
                String gioiTinh;
                if (rbMale.isSelected()) gioiTinh = "Nam";
                else gioiTinh = "Nu";
                
                String nganhHoc = (String) cbNganhHoc.getSelectedItem();
                double tongDiem = Double.parseDouble(txtTongD.getText());
                if (xl.updateTS(soBD, hoTen, gioiTinh, nganhHoc, tongDiem)) {
                    loadTableData();
                    JOptionPane.showMessageDialog(null, "Sửa thành công!");
                } else {
                    JOptionPane.showMessageDialog(null, "Sửa thất bại!");
                }
            }
        });

        //Sự kiện nút xóa:
        btnXoa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String soBD = txtSoBD.getText();
                if (xl.deleteTS(soBD)) {
                    loadTableData();
                    JOptionPane.showMessageDialog(null, "Xóa thành công!");
                } else {
                    JOptionPane.showMessageDialog(null, "Xóa thất bại!");
                }
            }

        });

        //Sự kiện nút tìm kiếm:
        btnTimKiem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String SoBD = txtSoBD.getText();
                ResultSet rs = xl.findTS(SoBD); // Lấy tất cả thí sinh
                try {
                    tableModel.setRowCount(0); // Xóa dữ liệu cũ
                    while (rs.next()) {
                        // Lấy dữ liệu từ ResultSet
                        String Hoten = rs.getString("Hoten");
                        String GT = rs.getString("GT");
                        String NganhH = rs.getString("NganhH");
                        Double TongD = rs.getDouble("TongD");

                        // Tạo đối tượng Thisinh và sử dụng hàm Hocbong()
                        Thisinh ts = new Thisinh(SoBD, Hoten, GT, NganhH, TongD);
                        String HocBong = ts.Hocbong();

                        // Thêm dữ liệu vào bảng, bao gồm cột "Học Bổng"
                        tableModel.addRow(new Object[]{
                            SoBD,
                            Hoten,
                            GT,
                            NganhH,
                            TongD,
                            HocBong
                        });
                    }
                } catch (SQLException x) {
                    JOptionPane.showMessageDialog(null, "Lỗi khi đọc dữ liệu: " + x.getMessage());
                }
            }
        });
        
     
        //Click chọn 1 hàng, hiển thị lên các SWING tương ứng:
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int currentRow = table.getSelectedRow();
                txtSoBD.setText(table.getValueAt(currentRow, 0).toString());
                txtHoten.setText(table.getValueAt(currentRow, 1).toString());
                
                // Xử lý radio button cho giới tính
                String gioiTinh = table.getValueAt(currentRow, 2).toString();
                if ("Nam".equals(gioiTinh)) {
                    rbMale.setSelected(true);
                } else if ("Nu".equals(gioiTinh)) {
                    rbFemale.setSelected(true);
                }

                // Hiển thị ngành học trên JComboBox
                cbNganhHoc.setSelectedItem(table.getValueAt(currentRow, 3).toString());

                // Hiển thị tổng điểm
                txtTongD.setText(table.getValueAt(currentRow, 4).toString());
            }
        });


    }

    public static void main(String[] args) {
        GUI_insertTS GUI = new GUI_insertTS();
        GUI.loadTableData();
    }
}
