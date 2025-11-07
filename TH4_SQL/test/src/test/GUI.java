package test;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI extends JFrame {
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JTextField nameField;
    private JTextField authorField;
    private JButton addButton;

    public GUI() {
        // Cấu hình JFrame
        setTitle("Book Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(null); 

        // Tạo JTable và DefaultTableModel
        tableModel = new DefaultTableModel(new String[]{"Tên sách", "Tác giả", "Trạng thái"}, 0);
        bookTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBounds(20, 20, 550, 200);

        // Form nhập dữ liệu
        JLabel nameLabel = new JLabel("Tên sách:");
        nameLabel.setBounds(20, 240, 80, 25);
        nameField = new JTextField();
        nameField.setBounds(100, 240, 200, 25);

        JLabel authorLabel = new JLabel("Tác giả:");
        authorLabel.setBounds(20, 280, 80, 25);
        authorField = new JTextField();
        authorField.setBounds(100, 280, 200, 25);

        addButton = new JButton("Thêm sách");
        addButton.setBounds(320, 260, 150, 30);
        addButton.addActionListener(new AddBookAction());

        // Thêm các thành phần vào JFrame
        add(scrollPane);
        add(nameLabel);
        add(nameField);
        add(authorLabel);
        add(authorField);
        add(addButton);

        setVisible(true);
    }

    // ActionListener cho nút "Thêm sách"
    private class AddBookAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();
            String author = authorField.getText();

            if (name.isEmpty() || author.isEmpty()) {
                JOptionPane.showMessageDialog(null,"Vui long nhap du thong tin");
                return;
            }

            // Thêm sách vào bảng
            tableModel.addRow(new Object[]{name, author, "Chưa mượn"});
            nameField.setText("");
            authorField.setText("");
        }
    }

    public static void main(String[] args) {
        GUI test = new GUI();
    }
}
