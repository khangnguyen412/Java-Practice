package src.lecture6;

public class oop_static_method {
    private String name;
    private int age;
    private String address;

    /**
     * Constructor (mặc định của java)
     * Constructor là một phương thức đặc biệt được gọi khi tạo ra một đối tượng
     * Constructor có cùng tên với class
     * Constructor không có kiểu trả về
     */
    public oop_static_method() {
        this.name = "Quoc Khang";
        this.age = 20;
        this.address = "Ho Chi Minh City";
    }

    /**
     * Phương thức tĩnh (static method)
     * Phương thức tĩnh có thể được gọi mà không cần tạo ra một đối tượng
     */
    public static void static_method_example() {
        System.out.println("Static method example");
    }

    /**
     * Phương thức không tĩnh (non-static method)
     * Phương thức không tĩnh có thể được gọi khi đã tạo ra một đối tượng
     */
    public void non_static_method_example() {
        System.out.println("Non-static method example");
    }

}