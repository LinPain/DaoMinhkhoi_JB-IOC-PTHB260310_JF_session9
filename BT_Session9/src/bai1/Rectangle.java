package bai1;

import java.util.Scanner;

public class Rectangle {
    // Khai báo 2 thuộc tính private
    private double width;
    private double height;

    // Constructor để khởi tạo giá trị
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Phương thức tính diện tích
    public double getArea() {
        return width * height;
    }

    // Phương thức tính chu vi
    public double getPerimeter() {
        return (width + height) * 2;
    }

    // Phương thức in thông tin
    public void printInfo() {
        System.out.println("Rectangle [Width: " + width + ", Height: " + height + "]");
        System.out.println("Area: " + getArea());
        System.out.println("Perimeter: " + getPerimeter());
    }
}
