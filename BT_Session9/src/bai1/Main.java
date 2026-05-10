package bai1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập dữ liệu từ bàn phím
        System.out.print("Nhap chieu rong (width): ");
        double w = sc.nextDouble();
        System.out.print("Nhap chieu dai (height): ");
        double h = sc.nextDouble();

        // Tạo đối tượng Rectangle
        Rectangle r1 = new Rectangle(w, h);

        // Gọi các phương thức và in kết quả
        System.out.println("\n--- Ket qua ---");
        r1.printInfo();
    }
}
