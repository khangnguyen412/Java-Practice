package src.lecture5;

public class string_method {
    protected static void string_method_function() {
        // Sử dụng String (không hiệu quả với nhiều thao tác)
        long start_time = System.currentTimeMillis();
        String result = "";
        for (int i = 1; i <= 100000; i++) {
            result += 'a';
        }
        long end_time = System.currentTimeMillis();
        System.out.println("Time: " + (end_time - start_time) + "ms");

        // Sử dụng StringBuilder (hiệu quả với nhiều thao tác)
        start_time = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder(); 
        for (int i = 1; i <= 100000; i++) {
            sb.append('a');
        }
        String result2 = sb.toString();
        end_time = System.currentTimeMillis();
        System.out.println("Time: " + (end_time - start_time) + "ms");
    }

    public static void main(String[] args) {
        System.out.println("=== StringBuilder vs String ===");
        string_method_function();
    }
}
