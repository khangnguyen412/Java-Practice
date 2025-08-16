package src.lecture7;

/**
 * Ghi đè
 */
public class oop_override extends oop_inheritance {
    private String salary;

    public oop_override(String name, int age, String address, String salary) {
        super(name, age, address);
        this.salary = salary;
    }


    public void setSalary(String salary){
        this.salary = salary;
    }

    public String getSalary(){
        return salary;
    }

    @Override
    public void display_info() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Address: " + getAddress());
        System.out.println("Salary: " + getSalary());
    }
}