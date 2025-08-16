package src.lecture5;

public class string_class {
    protected static void string_class_function() {

        String text = "  Hello World Java  ";
        String name = "Nguyen Van A";
        String email = "user@example.com";

        // 1. Ký tự độ dài chuỗi
        System.out.println("text.length(): " + text.length());
        System.out.println("name.length(): " + name.length());
        System.out.println("email.length(): " + email.length());

        // 2. Truy cập ký tự
        System.out.println("text.charAt(0): " + text.charAt(0));
        System.out.println("name.charAt(4): " + name.charAt(4));
        System.out.println("email.charAt(7): " + email.charAt(7));

        // 3. Concatenation (nối chuỗi)
        System.out.println("text + name: " + text + " - " + name);

        // 4. Cắt chuỗi
        System.out.println("text.substring(0, 5): " + text.substring(0, 5));
        System.out.println("name.substring(7): " + name.substring(7));
        System.out.println("email.substring(0, 4): " + email.substring(0, 4));

        // 5. Trim (loại bỏ khoảng trắng đầu cuối)
        System.out.println("Original: '" + text + "'");
        System.out.println("Trimmed: '" + text.trim() + "'");

        // 6. To uppercase/lowercase
        System.out.println("Upper case: " + text.toUpperCase());
        System.out.println("Lower case: " + text.toLowerCase());

        // 7. Replace
        System.out.println("Replace: " + text.replace("World", "Java"));

        // 8. Contains
        System.out.println("Contains 'Java': " + text.contains("Java"));
        System.out.println("Contains 'Python': " + text.contains("Python"));

        // 9. Index of
        System.out.println("Index of 'World': " + text.indexOf("World"));
        System.out.println("First Index of  'a': " + text.indexOf('a'));

        // 10. Last index of
        System.out.println("Last index of 'a': " + text.lastIndexOf('a'));

        // 11. Starts with / Ends with
        System.out.println("Starts with 'Hello': " + text.startsWith("Hello"));
        System.out.println("Ends with 'Java': " + text.endsWith("Java"));

        // 12. Split
        String sentence = "Java,Python,C++,JavaScript";
        String[] languages = sentence.split(",");
        System.out.println("Split string:");
        for (String lang : languages) {
            System.out.println("  " + lang);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== String Class ===");
        string_class_function();
    }
}
