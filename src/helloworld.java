package src;

import java.util.Scanner;

public class helloworld {

    protected int a;
    protected int b;

    protected static int add(int a, int b) {
        return a + b;
    }

    protected static int sub(int a, int b) {
        return a - b;
    }

    protected static int mul(int a, int b) {
        return a * b;
    }

    protected static int div(int a, int b) {
        return a / b;
    }

    protected static void output (String operator, int a, int b) {
        switch (operator) {
            case "+":
                System.out.println("Addition of " + a + " and " + b + " is: " + add(a, b));
                break;
            case "-":
                System.out.println("Subtraction of " + a + " and " + b + " is: " + sub(a, b));
                break;
            case "*":
                System.out.println("Multiplication of " + a + " and " + b + " is: " + mul(a, b));
                break;
            case "/":
                System.out.println("Division of " + a + " and " + b + " is: " + div(a, b));
                break;
            default:
                System.out.println("Invalid operator!");
                break;
        }
        
    }

    protected static void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Basic caculator");
        System.out.print("Enter the first number:");
        int a = sc.nextInt();
        System.out.print("Enter the second number:");
        int b = sc.nextInt();
        System.out.print("Enter the operator:");
        String operator = sc.next();
        output(operator, a, b);
        sc.close();
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Java!");
        System.out.println("Hello World!");
        System.out.println("Java Version: " + System.getProperty("java.version"));

        // Ví dụ thêm một số tính toán đơn giản
        int a = 15;
        int b = 25;
        int sum = a + b;
        System.out.println("Sum of " + a + " and " + b + " is: " + sum);

        // Ví dụ vòng lặp
        System.out.println("Numbers from 1 to 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }

        // Ví dụ sử dụng hàm
        input();
    }
}