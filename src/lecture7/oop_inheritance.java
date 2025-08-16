package src.lecture7;

public class oop_inheritance {
    /**
     * Thuộc tính (fields)
     */
    protected String name;
    protected int age;
    protected String address;

    public oop_inheritance() {
    }

    public oop_inheritance(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() { 
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }

    public void setAddress(String address){
        this.address = address;
    }
    public String getAddress(){
        return address;
    }

    public void display_info() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
    }
}

class oop_extends_class extends oop_inheritance {
    /**
     * Kế thừa constructor của class cha
     * @param name
     * @param age
     * @param address
     * 
     * - super() là gọi constructor của class cha
     * - super(name, age, address) là gọi constructor của class cha có tham số
     * - constructor của class con chỉ có thể gọi một constructor cụ thể của class cha trong mỗi constructor của nó
     * - constructor của class con ko thể gọi chung tất cả constructor của class cha, chỉ có thể kế thừa từng constructor nạp chồng
     */
    public oop_extends_class(){
        super();
    }
    public oop_extends_class(String name, int age, String address){
        super(name, age, address);
    }
}

class main_class {
    public static void main(String[] args) {
        System.out.println("=== Demo Inheritance ===");
        oop_extends_class extends_class = new oop_extends_class("Khang", 25, "Ho Chi Minh City");
        extends_class.display_info();

        System.out.println("=== Demo Interface ===");
        oop_interface employee = new oop_interface("Khang", 25, "Ho Chi Minh City");
        employee.setCountry("Vietnam");
        employee.display_info();

        System.out.println("=== Demo Override ===");
        oop_override override = new oop_override("Khang", 25, "Ho Chi Minh City", "1000000");
        override.display_info();

        System.out.println("=== Demo Super Key ===");
        oop_super_key employee2 = new oop_super_key("Khang", 25, "Ho Chi Minh City", "2000000");
        employee2.display_info();

    }
}