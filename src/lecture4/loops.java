package src.lecture4;

public class loops {
    /**
     * For loop
     */
    protected static void for_loop() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }

    /**
     * While loop
     */
    protected static void while_loop() {
        int i = 0;
        while (i < 10) {
            System.out.println(i);
            i++;
        }
    }

    /**
     * Do-while loop
     */
    protected static void do_while_loop() {
        int i = 0;
        do {
            System.out.println(i);
            i++;
        } while (i < 10);
    }
    
    /**
     * For-each loop
     */
    protected static void for_each_loop() {
        int[] arr = {1, 2, 3, 4, 5};
        for (int i : arr) {
            System.out.println(i);
        }
    }

    /**
     * Break statement: dừng vòng lặp và thoát khỏi vòng lặp
     */
    protected static void break_statement() {
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.println(i);
        }
    }

    /**
     * Continue statement: bỏ qua lần lặp hiện tại và tiếp tục vòng lặp
     */
    protected static void continue_statement() {
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                continue;
            }
            System.out.println(i);
        }
    }


    public static void main(String[] args) {
        System.out.println("=== For loop ===");
        for_loop();
        System.out.println("=== While loop ===");
        while_loop();
        System.out.println("=== Do-while loop ===");
        do_while_loop();
        System.out.println("=== For-each loop ===");
        for_each_loop();
        System.out.println("=== Break statement ===");
        break_statement();
        System.out.println("=== Continue statement ===");
        continue_statement();
    }
}
