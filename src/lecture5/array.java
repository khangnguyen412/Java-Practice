package src.lecture5;

public class array {
    /**
     * Array cơ bản
     */
    protected static void array_basic() {
        /**
         * Khai báo mảng
         * 
         */
        int[] numbers; // Cách 1
        int numbers2[]; // Cách 2

        /**
         * 
         * Khởi tạo mảng: Mảng 5 phần tử, giá trị mặc định là 0
         */
        numbers = new int[5];
        System.out.println(numbers[0]);

        /**
         * Khai báo và khởi tạo cùng lúc
         */
        int[] scores = new int[3]; // Mảng 3 phần tử

        /**
         * Khởi tạo với giá trị ban đầu
         */
        int[] ages = { 20, 25, 30, 35 }; // Cách 1
        int[] grades = new int[] { 85, 90, 78, 92 }; // Cách 2

        /**
         * Duyệt mảng
         */
        for (int age : ages) {
            System.out.println(age);
        }

        /**
         * Duyệt phần tử mảng
         */
        System.out.println("first element: " + ages[0]);

        /**
         * Thay đổi giá trị
         */
        ages[0] = 100;
        System.out.println("first element after change: " + ages[0]);
    }

    /**
     * Thuộc tính mảng
     */
    protected static void array_properties() {
        int[] numbers = { 1, 2, 3, 4, 5 };
        System.out.println("length of array: " + numbers.length);

        /**
         * Duyệt mảng
         */
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("element at index " + i + ": " + numbers[i]);
        }

        /**
         * Duyệt mảng bằng enhanced for loop
         */
        for (int number : numbers) {
            System.out.println(number);
        }

        /**
         * Copy mãng
         */
        int[] copy_array = numbers.clone();
        for (int number : copy_array) {
            System.out.println(number);
        }
    }

    /**
     * Mảng đa chiều
     * 
     * @param args
     */
    protected static void multi_dimensional_array() {
        // Mảng 2 chiều (ma trận 3x3)
        int[][] matrix = new int[3][3];

        matrix[0][0] = 1;
        matrix[0][1] = 2;
        matrix[0][2] = 3;
        matrix[1][0] = 4;
        matrix[1][1] = 5;
        matrix[1][2] = 6;
        matrix[2][0] = 7;
        matrix[2][1] = 8;
        matrix[2][2] = 9;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.println("element at index [" + i + "][" + j + "]: " + matrix[i][j]);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Array basic ===");
        array_basic();
        System.out.println("=== Array properties ===");
        array_properties();
    }
}
