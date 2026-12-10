package com.hello;

public class Main {
    public static void main(String[] args) {
        System.out.println("Cong hai so \n");
        int result = add(5, 10);
        System.out.println("Result = " + result);
        showInformation("Nguyen Van An", 23, "Male");
        showDiemThiSinhVien("Nguyen Van An", 8, 9, 7);
        System.out.println("Tinh doan thang AB vói A(1,2) va B(3,4): " + tinhDoanThang(1, 2, 3, 4));
        System.out.print("Kiem tra so chan le voi so 4: ");
        isEven(4);
        System.out.println("Kết quả của phép tính (a-b)/2 với a=11 và b=4: " + subdiv2(11, 4));
    }

    public static int add(int a, int b) {
        return a + b;
    }

    // Hiển thị thông tin ra màn hình
    public static void showInformation(String name, int age, String sex) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Sex: " + sex);
    }
    public static void showDiemThiSinhVien(String name, int diemToan, int diemAnh, int diemHoa) {
        System.out.println("Name: " + name);
        System.out.println("Diem Toan: " + diemToan);
        System.out.println("Diem Anh: " + diemAnh);
        System.out.println("Diem Hoa: " + diemHoa);
    }
    public static float tinhDoanThang(int x1, int y1, int x2, int y2) {
        float doanThang = (float) Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
        return doanThang;
    }
    public static void isEven(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " là số chẵn");
        } else {
            System.out.println(number + " là số lẻ");
        }
    }
    public static float subdiv2(int a, int b) {
        return (float) (a - b)/2;
    }
}