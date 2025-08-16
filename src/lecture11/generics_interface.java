package src.lecture11;

interface generics_interface_example<T> {
    void set(T Item);

    T get();

    int size();
}

public class generics_interface implements generics_interface_example<String> {
    private String item;

    public void set(String item) {
        this.item = item;
    }

    public String get() {
        return item;
    }

    public int size() {
        return item != null ? 1 : 0;
    }
}
