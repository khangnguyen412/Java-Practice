package src.lecture8;

import java.util.*;

public class collections_set_interface {

    /**
     * HashSet - là một collection không cho phép có phần tử trùng lặp, không đảm
     * bảo sắp
     * xếp thứ tự
     * 
     */
    public static void hash_set() {
        Set<String> hash_set = new HashSet<>();
        hash_set.add("apple");
        hash_set.add("banana");
        hash_set.add("orange");
        hash_set.add("apple"); // Set không cho phép có phần tử trùng lặp
        System.out.println("HashSet: " + hash_set);
        System.out.println("HashSet contains 'Apple': " + hash_set.contains("Apple"));
        
        hash_set.remove("orange");
        System.out.println("HashSet after remove 'orange': " + hash_set); 
    }

    /**
     * TreeSet - là một collection không cho phép có phần tử trùng lặp, sắp xếp theo
     * thứ tự tăng dần
     */
    public static void tree_set() {
        Set<String> tree_set = new TreeSet<>();
        tree_set.add("apple");
        tree_set.add("banana");
        tree_set.add("orange");
        tree_set.add("apple");
        System.out.println("TreeSet: " + tree_set);
    }

    /**
     * LinkedHashSet - là một collection không cho phép có phần tử trùng lặp, sắp
     * xếp theo thứ tự nhập vào
     */
    public static void linked_hash_set() {
        Set<String> linked_hash_set = new LinkedHashSet<>();
        linked_hash_set.add("apple");
        linked_hash_set.add("banana");
        linked_hash_set.add("orange");
        linked_hash_set.add("apple"); // Set không cho phép có phần tử trùng lặp
        System.out.println("LinkedHashSet: " + linked_hash_set);
    }

}