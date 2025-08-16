package src.lecture9;

import java.util.*;

class invalid_age_exception extends Exception {
    public invalid_age_exception(String message) {
        super(message);
    }
}

public class exception {
    public static void exception_try_catch() {
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
            System.out.println("Can't divide by zero");
        }
    }

    public static void multiple_catch_block() {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Input the first number: ");
            int num1 = Integer.parseInt(sc.nextLine());

            System.out.print("Input the second number: ");
            int num2 = Integer.parseInt(sc.nextLine());

            int result = num1 / num2;
            System.out.println("Result: " + result);

            // Mảng ví dụ
            int[] array = new int[3];
            array[num1] = 100; // Có thể gây lỗi nếu number >= 3

        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block");
        }
    }

    public static void throw_exception() {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Input your age: ");
            int age = Integer.parseInt(sc.nextLine());
            validate(age);
            System.out.println("Valid age: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }
    }

    public static void throws_exception(int age) throws invalid_age_exception {
        if (age < 5) {
            throw new invalid_age_exception("Invalid age");
        }
        System.out.println("Valid age: " + age);
    }

    protected static void validate(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age can't smaller than 0");
        }
        if (age > 150) {
            throw new IllegalArgumentException("Age can't bigger than 150");
        }
    }
}

class main_class {
    public static void main(String[] args) {
        System.out.println("=== Exceptions ===");
        exception.exception_try_catch();

        System.out.println("=== Multiple Catch Block ===");
        exception.multiple_catch_block();

        System.out.println("=== Throw Exception ===");
        exception.throw_exception();

        System.out.println("=== Throws Exception ===");
        try {
            exception.throws_exception(19);
        } catch (invalid_age_exception e) {
            System.out.println("invalid_age_exception: " + e.getMessage());
        }
    }
}