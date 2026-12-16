class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class pblm3 {
    public static void main(String[] args) {

        Box<Integer> b1 = new Box<>();
        b1.setValue(100);

        Box<String> b2 = new Box<>();
        b2.setValue("Java Programming");

        Box<Double> b3 = new Box<>();
        b3.setValue(25.75);

        System.out.println("Integer: " + b1.getValue());
        System.out.println("String: " + b2.getValue());
        System.out.println("Double: " + b3.getValue());
    }
}

