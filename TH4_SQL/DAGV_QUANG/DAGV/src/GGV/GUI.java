/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GGV;

import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class GUI {
    public class GUIGiangVien extends JFrame{
    private int currentRow = -1;
    public GUIGiangVien(){
        
        setSize(800, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        //
        JLabel lbmnv = new JLabel("Mã định danhn: ");
        lbmnv.setBounds(10, 10, 100, 30);
        JTextField tfmnv = new JTextField();
        tfmnv.setBounds(120, 10, 100, 30);
        
        JLabel lbht = new JLabel("Họ tên: ");
        lbht.setBounds(10, 50, 100, 30);
        JTextField tfht = new JTextField();
        tfht.setBounds(120, 50, 100, 30);
        
        JLabel lbdch = new JLabel("Giới tính: ");
        lbdch.setBounds(10, 90, 100, 30);
        JComboBox<String> cb = new JComboBox<>(new String[]{"Nam","Nữ"});
        cb.setBounds(120, 90, 100, 30);
        
        JLabel lbdv = new JLabel("Đơn vị: ");
        lbht.setBounds(10, 50, 100, 30);
        JTextField tfdv = new JTextField();
        tfdv.setBounds(120, 50, 100, 30);
                
        JLabel lbl = new JLabel("Số công trình: ");
        lbl.setBounds(10, 130, 100, 30);
        JTextField tfl = new JTextField();
        tfl.setBounds(120, 130, 100, 30);
        
        // buttons
        JButton btThem = new JButton("Thêm");
        btThem.setBounds(10, 200, 80, 20);
        
        JButton btSua = new JButton("Sửa");
        btSua.setBounds(110, 200, 80, 20);
        
        JButton btXoa = new JButton("Xóa");
        btXoa.setBounds(210, 200, 80, 20);
        
        // table
        String columns[] = {"Mã nhân viên", "Họ tên", "Địa chỉ", "Lương"};
        String data[][] = {};
        DefaultTableModel tableModel = new DefaultTableModel(data, columns){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
        };
        JTable table = new JTable(tableModel);
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(300, 10, 490, 380);
        
        
        
        // add controls 
        add(lbmnv);
        add(tfmnv);
        add(lbht);
        add(tfht);
        add(lbdv);
        add(tfdv);
        add(lbdch);
        add(cb);
        add(lbl);
        add(tfl);
        
        add(btThem);
        add(btSua);
        add(btXoa);
        
        add(jsp);
        //
        
        loadData(tableModel);
    }
    private void loadData(DefaultTableModel tableModel){
        try {
            tableModel.setRowCount(0);
            tableModel.fireTableDataChanged();
            XLGV xl= new XLGV();
            ResultSet res = xl.getAllData();
            if(res != null){
                while(res.next()){
                    tableModel.addRow(new String []{res.getString(1), res.getString(2), res.getString(3), res.getInt(4)+""});
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Error load data: "+e.getMessage());
        }
    }

    }
}