/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testui;
import java.awt.*;
//import java.awt.event.ActionEvent;

public class UI {
    void draw(){
        Frame a = new Frame("Application");
        a.setVisible(true);
        a.setSize(550,500);
        a.setLocation(550,550);//vị trí góc trên cùng màn hình bên trái là vị trí O(0,0)
        a.setBackground(Color.pink);
        // Label: ô văn bản
        Label user = new Label("Tài khoản",0); //Chỉ truyên 0:left, 1: center, 2: right;
        Label pw = new Label("Mật khẩu",1);
        pw.setBounds(100,250,100,100);
        user.setBounds(100,100,100,100);
        
        //Muốn thêm cái gì vào form: phải new-->add:
        a.add(user);
        a.add(pw);
    }
}
