package src.lecture11;

import java.util.*;

/**
 * - Annotations là một cơ chế cho phép bạn thêm metadata (dữ liệu mô tả) vào
 * code Java mà không ảnh hưởng đến hành vi của chương trình. Chúng được sử dụng
 * để cung cấp thông tin cho compiler, IDE, hoặc runtime.
 * 
 * @Override - Đảm bảo override đúng
 * @Deprecated - Báo lỗi khi dùng
 * @SuppressWarnings - Bỏ qua cảnh báo
 * @FunctionalInterface - Đảm bảo interface chức năng
 */
public class annotations {
    public void annotations_example() {
        System.out.println("annotations @Override: old annotations");
    }

    public void example_annotations_2() {
        System.out.println("annotations @Override: old annotations");
    }

    @Deprecated
    public void example_annotations_3() {
        System.out.println("annotations @Deprecated: old method");
    }

    public void example_annotations_4() {
        System.out.println("annotations @Deprecated: new method");
    }

    public void example_annotations_5() {
        /**
         * SuppressWarnings - Bỏ qua cảnh báo biến không dùng
         */
        @SuppressWarnings("unused")
        int used_variable = 10;

        /**
         * SuppressWarnings - Bỏ qua cảnh báo không sử dụng
         */
        // @SuppressWarnings("unchecked")
        List<String> list = new ArrayList<>();
        list.add("Khang");
        list.add("Quoc");
        System.out.println("List Name: " + list);
    }
}

@FunctionalInterface
interface annotations_interface {
    void annotations_interface_method(String name);
}

class annotations_children extends annotations {
    @Override
    public void annotations_example() {
        System.out.println("annotations @Override: new annotations");
    }
}

class main_class {
    public static void main(String[] args) {
        System.out.println("=== Annotations Override ===");
        annotations_children annotations_children = new annotations_children();
        annotations_children.annotations_example();
        annotations_children.example_annotations_2();
        annotations annotations_children_2 = new annotations_children();
        annotations_children_2.annotations_example();

        System.out.println("=== Annotations Deprecated ===");
        annotations_children.example_annotations_3();
        annotations_children.example_annotations_4();

        System.out.println("=== Annotations SuppressWarnings ===");
        annotations_children.example_annotations_5();

        System.out.println("=== Annotations Functional Interface ===");
        annotations_interface annotations_interface = (name) -> System.out.println("Hello " + name);
        annotations_interface.annotations_interface_method("Khang");

        System.out.println("=== Annotations Custom ===");
        custom_annotations custom_annotations_class = new custom_annotations();
        custom_annotations_class.doing_something();

        System.out.println("=== Generics ===");
        generics<String> generics_string = new generics<>();
        generics_string.setContent("khang");
        String value = generics_string.getContent();
        System.out.println("Generics: " + value);

        System.out.println("=== Generics Interface ===");
        generics_interface generics_interface = new generics_interface();
        generics_interface.set("khang");
        System.out.println("Generics Interface: " + generics_interface.get());
    }
}