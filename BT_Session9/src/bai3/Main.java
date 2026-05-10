package bai3;

public class Main {
    public static void main(String[] args) {
        // 1. Tạo 3 đối tượng Student
        Student s1 = new Student("Nguyen Van A", 3.5);
        Student s2 = new Student("Le Thi B", 3.8);
        Student s3 = new Student("Tran Van C", 2.9);

        // 2. In thông tin từng sinh viên
        System.out.println("--- Danh sach sinh vien ---");
        s1.printInfo();
        s2.printInfo();
        s3.printInfo();

        // 3. In ra tổng số sinh viên thông qua phương thức static
        System.out.println("---------------------------");
        System.out.println("Tong so sinh vien da tao: " + Student.getCount());
    }
}
