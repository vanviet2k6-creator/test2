package com.mycompany.testproject; // Tên package có thể thay đổi tùy theo project của bạn

// 1. Tạo một class tên là Test có thể lưu trữ một đối tượng thuộc kiểu T
public class Test<T> {
    
    // 2. Khai báo một biến private kiểu T
    private T data;

    // 3. Viết phương thức set(T t) để gán giá trị
    public void set(T t) {
        this.data = t;
    }

    // 4. Viết phương thức get() trả về giá trị đó
    public T get() {
        return this.data;
    }

    // 5. Viết hàm main để kiểm thử
    public static void main(String[] args) {
        
        // Kiểm thử với Test<Integer>
        Test<Integer> integerTest = new Test<>();
        integerTest.set(100); // Gán giá trị số nguyên
        System.out.println("Giá trị Integer: " + integerTest.get());

        // Kiểm thử với Test<String>
        Test<String> stringTest = new Test<>();
        stringTest.set("Chào mừng bạn đến với Java Generic!"); // Gán giá trị chuỗi
        System.out.println("Giá trị String: " + stringTest.get());
    }
}