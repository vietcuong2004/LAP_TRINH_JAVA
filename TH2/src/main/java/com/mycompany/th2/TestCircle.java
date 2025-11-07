package com.mycompany.th2;

public class TestCircle { // lưu file dưới tên "TestCircle.java"
    public static void main(String[] args) {
        // Khai báo và khởi tạo đối tượng Circle c1 với bán kính và màu mặc định
        Circle c1 = new Circle();
        // Sử dụng dấu chấm (dot operator) để gọi các phương thức của đối tượng c1
        System.out.println("The circle has radius of " + c1.getRadius() + " and area of " + c1.getArea());

        // Khai báo và khởi tạo đối tượng Circle c2 với bán kính cho trước và màu mặc định
        Circle c2 = new Circle(2.0);
        // Sử dụng dấu chấm để gọi các phương thức của đối tượng c2
        System.out.println("The circle has radius of " + c2.getRadius() + " and area of " + c2.getArea());
    }
}
