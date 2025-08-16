package src.lecture7;

/**
 * Ghi đè
 */
public class oop_super_key extends oop_inheritance {
    private String salary;

    public oop_super_key(String name, int age, String address, String salary) {
        super(name, age, address);
        this.salary = salary;
    }


    public void setSalary(String salary){
        this.salary = salary;
    }

    public String getSalary(){
        return salary;
    }

    /**
     * Ghi đè phương thức display_info() của lớp cha
     */
    public void display_info() {
        super.display_info();
        System.out.println("New Salary: " + getSalary());
    }
}