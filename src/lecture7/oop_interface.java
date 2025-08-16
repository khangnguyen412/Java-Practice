package src.lecture7;

interface country_info {
    void country();
    default void country_name() {
        System.out.println("Vietnam");
    }
}

/**
 * Đa kế thừa
 */
public class oop_interface extends oop_inheritance implements country_info{
    public String country;
    public oop_interface (String name, int age, String address) {
        super(name, age, address);
    }
    
    @Override
    public void country() {
        System.out.println(country);
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountry() {
        return country;
    }

    public void display_info() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Address: " + getAddress());
        System.out.println("Country: " + getCountry());
    }
}