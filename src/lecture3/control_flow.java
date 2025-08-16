package src.lecture3;

public class control_flow {
    /**
     * Toán tử số học
     * 
     * @param args
     */
    protected static void arithmetic_operators() {
        int a = 10;
        int b = 5;

        int sum = a + b;
        System.out.println("sum: " + sum);

        int sub = a - b;
        System.out.println("sub: " + sub);

        int mul = a * b;
        System.out.println("mul: " + mul);

        int div = a / b;
        System.out.println("div: " + div);

        int mod = a % b;
        System.out.println("mod: " + mod);
    }

    /**
     * Toán tử so sánh
     * 
     * @param args
     */
    protected static void comparison_operators() {
        int a = 10;
        int b = 5;

        boolean is_equal = a == b;
        System.out.println("is_equal: " + is_equal);

        boolean is_not_equal = a != b;
        System.out.println("is_not_equal: " + is_not_equal);
    }

    /**
     * Toán tử logic
     * 
     * @param args
     */
    protected static void logical_operators() {
        boolean a = true;
        boolean b = false;

        System.out.println("and: " + (a && b));
        System.out.println("or: " + (a || b));
        System.out.println("not: " + (!a));
        System.out.println("xor: " + (a ^ b));
    }

    /**
     * Toán tử gán
     * 
     * @param args
     */
    protected static void assignment_operators() {
        int a = 10;

        // Gán giá trị
        a = 20;
        System.out.println("a = 20, a = " + a);

        // Gán giá trị và cộng
        a += 10;
        System.out.println("a += 10, a = " + a);

        // Gán giá trị và trừ
        a -= 10;
        System.out.println("a -= 10, a = " + a);

        // Gán giá trị và nhân
        a *= 10;
        System.out.println("a *= 10, a = " + a);

        // Gán giá trị và chia
        a /= 10;
        System.out.println("a /= 10, a = " + a);

        // Gán và chia lấy dư
        a %= 3; // a = a % 3
        System.out.println("a %= 3, a = " + a); // 2
    }

    /**
     * Toán tử điều khiển luồng
     * if-else statements
     * 
     * @param args
     */
    protected static void if_else_statements() {
        int a = 10;
        int b = 5;

        if (a > b) {
            System.out.println("a is greater than b");
        } else {
            System.out.println("a is not greater than b");
        }

        if (a > 11) {
            System.out.println("a is greater than 11");
        } else if (a >= 10) {
            System.out.println("a is greater than or equal to 10");
        } else {
            System.out.println("a is not greater than 10");
        }
    }

    /**
     * Toán tử điều khiển luồng
     * switch statements
     * 
     * @param args
     */
    protected static void switch_statements() {
        int a = 10;

        switch (a) {
            case 1:
                System.out.println("a is 1");
                break;
            case 2:
                System.out.println("a is 2");
                break;
            default:
                System.out.println("a is not 1 or 2");
                break;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Arithmetic operators ===");
        arithmetic_operators();
        System.out.println("=== Comparison operators ===");
        comparison_operators();
        System.out.println("=== Logical operators ===");
        logical_operators();
        System.out.println("=== Assignment operators ===");
        assignment_operators();
        System.out.println("=== If-else statements ===");
        if_else_statements();
        System.out.println("=== Switch statements ===");
        switch_statements();
    }
}
