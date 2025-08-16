package src.lecture6;

/**
 * Class là gì?
 * Class là khuôn mẫu để tạo ra các đối tượng (object)
 * Class là một tập hợp các thuộc tính (attribute) và phương thức (method)
 */
public class oop_class {
    /**
     * Thuộc tính (fields)
     */
    private String name;
    private int age;
    private String address;

    /**
     * Constructor (mặc định của java)
     * Constructor là một phương thức đặc biệt được gọi khi tạo ra một đối tượng
     * Constructor có cùng tên với class
     * Constructor không có kiểu trả về
     */
    public oop_class() {
    }

    /**
     * Constructor có tham số
     * @param name
     * @param age
     * @param address
     */
    public oop_class(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }


    /**
     * Phương thức (methods)
     */
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public void display_info() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
    }
}

class main_class {
    public static void main(String[] args) {
        System.out.println("=== Demo Class ===");
        oop_class student1 = new oop_class();
        student1.setName("Quoc Khanh");
        student1.setAge(20);
        student1.setAddress("Hanoi");
        student1.display_info();
        
        System.out.println("=== Demo Class 2 ===");
        oop_class student2 = new oop_class("Khang", 20, "Hanoi");
        student2.display_info();

        System.out.println("=== Demo Constructor ===");
        oop_constructor student3 = new oop_constructor();
        student3.display_info();

        System.out.println("=== Demo Constructor With 2 Parameters ===");
        oop_constructor student3_with_2param = new oop_constructor("Quoc Khang", 25);
        student3_with_2param.display_info();

        System.out.println("=== Demo Constructor With 3 Parameters ===");
        oop_constructor student3_with_3param = new oop_constructor("Quoc Khang", 25, "Ho Chi Minh");
        student3_with_3param.display_info();

        System.out.println("=== Demo Constructor Overloading ===");
        oop_constructor_overloading student4 = new oop_constructor_overloading();
        student4.display_info();

        System.out.println("=== Demo Constructor Overloading With 2 Parameter ===");
        oop_constructor_overloading student4_with_2param = new oop_constructor_overloading("Quoc Khang", 20);
        student4_with_2param.display_info();
        
        System.out.println("=== Demo Static Method ===");
        oop_static_method.static_method_example(); // Gọi phương thức tĩnh (không cần tạo đối tượng) 

        System.out.println("=== Demo Non-Static Method ===");
        oop_static_method non_static_method = new oop_static_method(); // Tạo đối tượng để gọi phương thức không tĩnh
        non_static_method.non_static_method_example(); // Gọi phương thức không tĩnh

        System.out.println("=== Demo Access Modifier ===");
        oop_access_modifier access_modifier = new oop_access_modifier();
        /**
         *  Không truy cập được từ bên ngoài, bất kể đâu, chỉ có thể truy cập nội bộ của class
         */
        // access_modifier.private_method();
        /**
         *  Truy cập được từ bên ngoài, nhưng chỉ có thể truy cập trong cùng package (package src.lecture6)
         */
        access_modifier.protected_method();
        /**
         *  Truy cập được từ bên ngoài, bất kể đâu
         */
        access_modifier.public_method();
    }
}