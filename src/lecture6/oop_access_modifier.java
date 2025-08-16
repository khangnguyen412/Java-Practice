package src.lecture6;

public class oop_access_modifier {
    private String private_field;
    public String public_field;
    protected String protected_field;

    public oop_access_modifier() {
        this.private_field = "Private field";
        this.public_field = "Public field";
        this.protected_field = "Protected field";
    }

    private void private_method() {
        System.out.println("Private method");
    }

    protected void protected_method() {
        System.out.println("Protected method");
    }

    public void public_method() {
        System.out.println("Public method");
    }

    public void display_access_modifier_attribute() {
        System.out.println("Private field: " + this.private_field);
        System.out.println("Public field: " + this.public_field);
        System.out.println("Protected field: " + this.protected_field);
    }

    public void display_access_modifier_method() {
        private_method();
        protected_method();
        public_method();
    }

}