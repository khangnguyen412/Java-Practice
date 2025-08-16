package src.lecture11;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME) // Annotation tồn tại trong runtime
@Target(ElementType.TYPE) // Dùng cho class
@interface custom_annotations_interface {
    String name();
    String email() default "khangquoc@gmail.com";
    int age() default 1;
}

@custom_annotations_interface(name = "Khang Quoc", email = "khangquoc@gmail.com", age = 2)
public class custom_annotations {

    public void doing_something() {
        System.out.println("Doing something");
    }
}