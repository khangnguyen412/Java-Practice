package src.lecture10;

import java.util.*;
import java.util.stream.*;

/**
 * - Stream API dùng để xử lý dữ liệu (list, array, set...) theo cách hiện đại
 * ngắn gọn, dễ đọc.
 * - Stream API giải thích đơn giản là dòng dữ liệu – giống như dòng nước chảy
 * qua ống, bạn có thể lọc, thay đổi, tính toán dọc đường.
 */
public class stream_operations {
    public static void stream_operations_function() {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "Frank");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        /**
         * Lọc số chẵn
         */
        List<Integer> list1 = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println("List of even numbers: " + list1);

        /**
         * Viết hoa toàn bộ tên
         */
        List<String> list2 = names.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("List of upper case names: " + list2);

        /**
         * Sắp Xếp
         */
        List<String> sorted = names.stream().sorted().collect(Collectors.toList());
        System.out.println("Sorted names: " + sorted);

        /**
         * Duyệt và xử lý
         */
        names.stream().forEach(name -> System.out.println("xin chào: " + name));

        /**
         * Gom kết quả
         */
        List<Integer> list3 = numbers.stream().filter(n -> n%2 == 0).map(n -> n * 2).collect(Collectors.toList());
        list3.stream().forEach(n -> System.out.println("result:" + n));
    }
}