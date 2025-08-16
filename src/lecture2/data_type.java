package src.lecture2;

public class data_type {
    /**
     * Các kiểu dữ liệu trong Java
     * 8 Kiểu dữ liệu nguyên thủy:
     * 1. byte
     * 2. short
     * 3. int
     * 4. long
     * 5. float
     * 6. double
     * 7. char
     * 8. boolean
     * 
     * @param args
     */
    protected static void data_type_primitive() {
        byte byte_value = 10;
        System.out.println("data type byte: " + byte_value);

        short short_value = 100;
        System.out.println("data type short: " + short_value);

        int int_value = 1000;
        System.out.println("data type int: " + int_value);

        long long_value = 10000;
        System.out.println("data type long: " + long_value);

        float float_value = 10.0f;
        System.out.println("data type float: " + float_value);

        double double_value = 10.0;
        System.out.println("data type double: " + double_value);

        char char_value = 'A';
        System.out.println("data type char: " + char_value);

        boolean boolean_value = true;
        System.out.println("data type boolean: " + boolean_value);

        String string_value = "Hello World!";
        System.out.println("data type String: " + string_value);
    }

    /**
     * Ép kiểu dữ liệu
     * 
     * @param args
     */
    protected static void casting() {
        byte byte_value = 10;

        int int_value = byte_value;
        System.out.println("casting data type int: " + int_value);

        long long_value = int_value;
        System.out.println("casting data type long: " + long_value);

        float float_value = int_value;
        System.out.println("casting data type float: " + float_value);

        double double_value = int_value;
        System.out.println("casting data type double: " + double_value);
    }

    /**
     * Ép kiểu dữ liệu thủ công
     * 
     * @param args
     */
    protected static void manual_casting() {
        int int_value = 1000;

        long long_value = (long) int_value;
        System.out.println("manual casting data type long: " + long_value);

        float float_value = (float) int_value;
        System.out.println("manual casting data type float: " + float_value);

        double double_value = (double) int_value;
        System.out.println("manual casting data type double: " + double_value);

        byte byte_value = (byte) int_value;
        System.out.println("manual casting data type byte: " + byte_value);

        short short_value = (short) int_value;
        System.out.println("manual casting data type short: " + short_value);
    }

    public static void main(String[] args) {

        System.out.println("=== Data type primitive ===");
        data_type_primitive();

        System.out.println("=== Casting ===");
        casting();

        System.out.println("=== Manual casting ===");
        manual_casting();
    }

}
