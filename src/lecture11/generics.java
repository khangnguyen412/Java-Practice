package src.lecture11;

/**
 * - Generics là một cơ chế cho phép bạn tạo ra các lớp, interface và phương thức
 * có thể hoạt động với nhiều kiểu dữ liệu khác nhau.
 * 
 * - Ưu điểm:
 *      + Code tái sử dụng
 *      + Type safety
 * 
 * - Nhược điểm:
 *      + Code phức tạp
 *      + Performance
 */
public class generics<T> { 
    private T content;

    public void setContent(T content) {
        this.content = content;
    }

    public T getContent() {
        return content;
    }
}
