package bai2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Tạo danh sách bằng ArrayList
        ArrayList<Book> list = new ArrayList<>();

        // Thêm các đối tượng sách vào danh sách
        list.add(new Book("Clean Code", "Robert C. Martin", 450000));
        list.add(new Book("Effective Java", "Joshua Bloch", 550000));
        list.add(new Book("Java Head First", "Kathy Sierra", 320000));

        // Duyệt danh sách bằng vòng lặp for-each
        System.out.println("--- DANH SACH SACH (DUNG ARRAYLIST) ---");
        for (Book b : list) {
            b.printInfo();
        }
    }
}
