package src.lecture10;

import java.util.*;
import java.util.stream.*;

/**
 * - Stream API dùng để xử lý dữ liệu (list, array, set...) theo cách hiện đại
 * ngắn gọn, dễ đọc.
 * - Stream API giải thích đơn giản là dòng dữ liệu – giống như dòng nước chảy
 * qua ống, bạn có thể lọc, thay đổi, tính toán dọc đường.
 */
public class stream_api {
    public static void stream_api_function() {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "Frank");

        /**
         * Non stream api
         */
        List<String> name_list = new ArrayList<>();
        for (String name : names) {
            if (name.length() > 3) {
                name_list.add(name);
            }
        }
        System.out.println("Name list without stream API " + name_list);

        /**
         * Stream api
         */
        List<String> name_list2 = names.stream().filter(name -> name.length() > 3).collect(Collectors.toList());
        System.out.println("Name list with stream API " + name_list2);

        /**
         * Tạo stream từ collection
         */
        List<String> name_list_collections = Arrays.asList("alice", "BOB", "charlie", "DAVE");
        Stream<String> name_list3 = name_list_collections.stream();
        System.out.println("Stream from collections: ");
        name_list3.forEach(System.out::println);

        /**
         * Tạo stream từ array
         */
        String[] name_list_arrays = { "alice", "BOB", "charlie", "DAVE" };
        Stream<String> name_list4 = Arrays.stream(name_list_arrays);
        System.out.println("Stream from arrays: ");
        name_list4.forEach(System.out::println);
        
        /**
         * Tạo Stream từ các giá trị
         */
        Stream<String> name_list5 = Stream.of("Alice", "Bob", "Charlie", "David", "Eve", "Frank");
        System.out.println("Stream from values: ");
        name_list5.forEach(System.out::println);
    }
}