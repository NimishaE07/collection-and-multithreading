class Box<T> {
    private T value;

    // Setter method
    void set(T value) {
        this.value = value;
    }

    // Getter method
    T get() {
        return value;
    }
}

public class BoxExample {
    public static void main(String[] args) {

        // Integer Box
        Box<Integer> intBox = new Box<>();
        intBox.set(123);
        System.out.println(intBox.get());

        // String Box
        Box<String> strBox = new Box<>();
        strBox.set("Hello");
        System.out.println(strBox.get());
    }
}
