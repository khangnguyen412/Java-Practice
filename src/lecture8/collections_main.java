package src.lecture8;

import java.util.*;

public class collections_main {
    public static void array_type() {
        List<String> array_list = new ArrayList<>();
        array_list.add("Java");
        array_list.add("Python");
        array_list.add("C++");
        array_list.add("C#");
        array_list.add("PHP");
        System.out.println("array_list: " + array_list);


        List<String> linked_list = new LinkedList<>();
        linked_list.add("Java");
        linked_list.add("Python");
        linked_list.add("C++");
        linked_list.add("C#");
        linked_list.add("PHP");
        System.out.println("linked_list: " + linked_list);


        Set<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("C#");
        set.add("PHP");
        System.out.println("set: " + set);


        Map<String, Integer> map = new HashMap<>();
        map.put("Java", 1);
        map.put("Python", 2);
        map.put("C++", 3);
        map.put("C#", 4);
        map.put("PHP", 5);
        System.out.println("map: " + map);

    }


    /**
     * Trả về kiểu ArrayList
     * @return
     */
    public static ArrayList<String> array_list() {
        /**
         * Các kiểu dữ liệu có sẵn trong ArrayList
         * + Primitive types: Integer, Double, Boolean, Character, Byte, Short, Long, Float
         * + String, Object
         */
        ArrayList<String> array_list = new ArrayList<>();
        array_list.add("Java");
        array_list.add("Python");
        array_list.add("C++");
        array_list.add("C#");
        array_list.add("PHP");
        return array_list;
    }

    /**
     * Sắp xếp ArrayList
     * - Không thể sắp xếp ArrayList kiểu Object
     */
    public static void array_list_sort(ArrayList<String> array_list) {
        Collections.sort(array_list);
    }

    public static void array_list_add(ArrayList<String> array_list, String element) {
        array_list.add(element);
    }
}

class main_class {
    public static void main(String[] args) {
        System.out.println("=== Array Type ===");
        collections_main.array_type();

        System.out.println("=== ArrayList ===");
        ArrayList<String> array_list = collections_main.array_list();
        System.out.println(array_list);

        System.out.println("=== ArrayList Sort ===");
        collections_main.array_list_sort(array_list);
        System.out.println("array_list: " + array_list);

        System.out.println("=== ArrayList With Object ===");
        List<collections_list_obj> students = new ArrayList<>();
        students.add(new collections_list_obj(1, "Nguyen A", 20));
        students.add(new collections_list_obj(2, "Nguyen B", 21));
        students.add(new collections_list_obj(3, "Nguyen C", 22));
        students.add(new collections_list_obj(4, "Nguyen D", 23));
        students.add(new collections_list_obj(5, "Nguyen E", 24));
        for (collections_list_obj student : students){
            System.out.println("students: " + student); // => tự động gọi hàm to string
        }
        
        System.out.println("=== Search ===");
        collections_list_obj search_student = new collections_list_obj(3, "Nguyen C", 22);
        int index = students.indexOf(search_student);
        if (index != -1){
            System.out.println("Found at index: " + index);
            System.out.println("Student info: " + students.get(index));
        }

        System.out.println("=== ArrayList Set Interface ===");
        collections_set_interface.hash_set();
        collections_set_interface.tree_set();
        collections_set_interface.linked_hash_set();
    }
}