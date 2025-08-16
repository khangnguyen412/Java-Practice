package src.lecture6;

public class oop_constructor_overloading {

    private String name;
    private int age;
    private String address;

    /**
     * Constructor_overloading
     * Constructor là kỹ thuật tạo nhiều constructor trong cùng một class với các tham số khác nhau
     */
    public oop_constructor_overloading() {
        this.name = "Quoc Khang 1";
        this.age = 20;
        this.address = "Ho Chi Minh City";
    }

    /**
     * Constructor_overloading có 2 tham số
     * @param name
     * @param age
     */
    public oop_constructor_overloading(String name, int age){
        this.name = name;
        this.age = age;
        this.address = "ho chi minh city";
    }

    /**
     * Constructor_overloading có 3 tham số
     * @param name
     * @param age
     * @param address
     */
    public oop_constructor_overloading(String name, int age, String address){
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public void display_info(){
        System.out.println("name: " + name);
        System.out.println("age: " + age);
        System.out.println("address: " + address);
    }
}