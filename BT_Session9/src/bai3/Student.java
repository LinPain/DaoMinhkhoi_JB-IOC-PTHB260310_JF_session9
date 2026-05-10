package bai3;

public class Student {
    // Thuộc tính private
    private String name;
    private double gpa;

    // Thuộc tính static để đếm số lượng sinh viên
    private static int count = 0;

    // Hằng số final (Dùng chung cho tất cả đối tượng hoặc riêng lẻ)
    public final double MIN_GPA = 0.0;
    public final double MAX_GPA = 4.0;

    // Constructor có tham số
    public Student(String name, double gpa) {
        // Sử dụng 'this' để phân biệt thuộc tính và tham số
        this.name = name;
        this.gpa = gpa;

        // Tăng giá trị static mỗi khi một đối tượng được khởi tạo
        count++;
    }

    // Phương thức in thông tin
    public void printInfo() {
        System.out.println("Student: " + name + " | GPA: " + gpa +
                " (Range: " + MIN_GPA + "-" + MAX_GPA + ")");
    }

    // Phương thức static để lấy tổng số sinh viên
    public static int getCount() {
        return count;
    }
}
