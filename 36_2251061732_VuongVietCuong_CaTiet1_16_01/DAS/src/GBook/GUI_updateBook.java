package GBook;

import java.sql.*;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class GUI_updateBook extends JFrame{
    private XLBook xl = new XLBook();
    private DefaultTableModel tableModel;

    //Load DataTable:
    public void LoadTableData(){
        ResultSet rs = xl.getAll();
        try{
            tableModel.setRowCount(0);
            while(rs.next()){
                String BookID = rs.getString(1);
                String Title = rs.getString(2);
                String Author = rs.getString("Author");
                String Genre = rs.getString("Genre");
                Double Price = rs.getDouble("Price");
                
                tableModel.addRow(new Object[]{
                    BookID,
                    Title,
                    Author,
                    Genre,
                    Price
                });
            }
        }
        catch(SQLException e){
            System.out.println("Error" + e.getMessage());
        }
    }
    public GUI_updateBook(){
        //Khởi tạo:
        setSize(1000,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        
        //Jlabel,Jtextfield:
        JLabel lbBookID = new JLabel("Book ID:");
        lbBookID.setBounds(10, 10, 100, 30);
        add(lbBookID);
        JTextField txtBookID = new JTextField();
        txtBookID.setBounds(80, 10, 200, 30);
        add(txtBookID);
        
        JLabel lbTitle = new JLabel("Title:");
        lbTitle.setBounds(10, 50, 100, 30);
        add(lbTitle);
        JTextField txtTitle = new JTextField();
        txtTitle.setBounds(80, 50, 200, 30);
        add(txtTitle);
        
        JLabel lbAuthor = new JLabel("Author:");
        lbAuthor.setBounds(10, 90, 100, 30);
        add(lbAuthor);
        JTextField txtAuthor = new JTextField();
        txtAuthor.setBounds(80, 90, 200, 30);
        add(txtAuthor);
        
        JLabel lbGenre = new JLabel("Genre:");
        lbGenre.setBounds(10, 130, 100, 30);
        add(lbGenre);
        
        //Jcombobox
        String[] Genre = {"Fiction", "Non-fiction", "Science"};
        JComboBox<String> cbGenre = new JComboBox<>(Genre);
        cbGenre.setBounds(80, 130, 200, 30);
        add(cbGenre);
        
        //JTable:
        String[] Columns = {"BookID", "Title", "Author", "Genre", "Price"};
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(Columns);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(350, 10, 550, 300);
        add(scrollPane);

        //JButton:
        JButton btnCapNhat = new JButton("Cập nhật");
        btnCapNhat.setBounds(10,170,100,30);
        add(btnCapNhat);
        
        JButton btnTimKiem = new JButton("Tìm kiếm");
        btnTimKiem.setBounds(150,170,100,30);
        add(btnTimKiem);
        
        //btnCapNhat.addActionListener((e) -> {
        //});
        //Khởi động:
        xl.getCon();
        setVisible(true);
    }
    
    
    public static void main(String[] args) {
        GUI_updateBook gui = new GUI_updateBook();
        gui.LoadTableData();
    }
}
