package src.lecture10;

import java.util.function.*;

public class lambda_expression {
    public static void lambda_functions() {
        /**
         * Nếu ko dùng lambda expression, phải dùng Sử dụng anonymous class
         */
        Runnable runnable1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Non lambda expression");
            }
        };

        /**
         * Lambda expression là một cách viết ngắn gọn hơn của anonymous class
         * Run Runnable là một hàm đã có sẵn trong thư viện java
         */
        Runnable runnable2 = () -> System.out.println("Lambda expression");

        runnable1.run();
        runnable2.run();
    }

    public static void lambda_syntax() {
        /**
         * Lambda expression ko có tham số
         */
        Runnable runnable3 = () -> {
            System.out.println("Lambda expression without parameter");
        };
        runnable3.run();

        /**
         * Lambda với một tham số
         * Consumer<T>
         * T: kiểu dữ liệu của tham số
         */
        Consumer<Integer> consumer = (Integer a) -> {
            System.out.println("Lambda expression with 1 parameter: " + a);
        };
        consumer.accept(10);

        /**
         * Lambda với hai tham số
         * BiConsumer<T,U>
         * T: kiểu dữ liệu của tham số thứ nhất
         * U: kiểu dữ liệu của tham số thứ hai
         */
        BiConsumer<String, Integer> bi_Consumer = (String a, Integer b) -> {
            System.out.println("Lambda expression with 2 parameters: My name is " + a + " and  " + b + " years old");
        };
        bi_Consumer.accept("Khang", 25);

        /**
         * Lambda với nhiều tham số
         * BinaryOperator<T>
         * T: kiểu dữ liệu của tham số và kết quả
         */
        BinaryOperator<Integer> binary_operator = (a, b) -> a + b;
        System.out.println("Check binary_operator: " + binary_operator.apply(10, 20));

        /**
         * Lambda với thân phức tạp
         * Function<T,R>
         * T: kiểu dữ liệu của tham số
         * R: kiểu dữ liệu của kết quả
         */
        Function<Integer, String> function = (num) -> {
            if (num > 18) {
                return "Check adult: " + num;
            } else {
                return "Check minor: " + num;
            }
        };
        System.out.println(function.apply(25));

        /**
         * Lambda với nhiều tham số
         * BiFunction<T,U,R>
         * T: kiểu dữ liệu của tham số thứ nhất
         * U: kiểu dữ liệu của tham số thứ hai
         * R: kiểu dữ liệu của kết quả
         */
        BiFunction<String, Integer, String> bi_function = (String a, Integer b) -> {
            return "Lambda expression with 3 parameters: My name is " + a + " and I am " + b + " years old";
        };
        System.out.println("Check bi_function: " + bi_function.apply("Khang", 25));

        /**
         * Predicate<T>
         * T: kiểu dữ liệu của tham số
         * boolean: kiểu dữ liệu trả về
         */
        Predicate<Integer> predicate = (num) -> num > 18;
        System.out.println("Check predicate: " + predicate.test(25));
    }
}

class main_class {
    public static void main(String[] args) {
        System.out.println("=== Lambda Expression ===");
        lambda_expression.lambda_functions();

        System.out.println("=== Lambda Syntax ===");
        lambda_expression.lambda_syntax();

        System.out.println("=== Functional Interface ===");
        functional_interface calculator = (a, b) -> a + b;
        System.out.println("Functional interface: " + calculator.calculate(10, 20));
        string_processor upper_case = (str) -> str.toUpperCase();
        System.out.println("String processor: " + upper_case.string_update("quoc khang"));

        System.out.println("=== Stream API ===");
        stream_api.stream_api_function();

        System.out.println("=== Stream Operations ===");
        stream_operations.stream_operations_function();
    }
}