package bai2;

public class Book {
    // Khai báo các thuộc tính private
    private String title;
    private String author;
    private double price;

    // Constructor để gán giá trị khi khởi tạo object
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Phương thức public để in thông tin
    public void printInfo() {
        System.out.println("Title: " + title + " | Author: " + author + " | Price: " + price);
    }
}
