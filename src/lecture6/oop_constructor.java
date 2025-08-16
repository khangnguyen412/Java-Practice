package src.lecture6;

public class oop_constructor {
    private String name;
    private int age;
    private String address;

    /**
     * Constructor (mặc định của java)
     * Constructor là một phương thức đặc biệt được gọi khi tạo ra một đối tượng
     * Constructor có cùng tên với class
     * Constructor không có kiểu trả về
     */
    public oop_constructor() {
        this.name = "Quoc Khang";
        this.age = 20;
        this.address = "Ho Chi Minh City";
        System.out.println("Constructor default");
    }

    /**
     * Constructor có tham số
     * @param name
     * @param age
     * @param address
     */
    public oop_constructor(String name, int age) {
        this.name = name;
        this.age = age;
        this.address = "Ho Chi Minh City";
        System.out.println("Constructor with 2 parameters");
    }

    /**
     * Constructor đầy đủ
     * @param name
     * @param age
     */
    public oop_constructor(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
        System.out.println("Constructor with 3 parameters");
    }

    /**
     * Constructor có tham số
     * @param name
     * @param age
     * @param address
     */
    public void display_info() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
    }
}