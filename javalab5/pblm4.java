import java.util.ArrayList;

class MyStack<T> {
    ArrayList<T> list = new ArrayList<>();

    void push(T value) {
        list.add(value);
        System.out.println(value + " pushed");
    }

    T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }

        return list.remove(list.size() - 1);
    }

    T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }

        return list.get(list.size() - 1);
    }

    boolean isEmpty() {
        return list.isEmpty();
    }
}

public class pblm4 {
    public static void main(String[] args) {

        MyStack<Integer> s1 = new MyStack<>();

        s1.push(10);
        s1.push(20);
        s1.push(30);

        System.out.println("Top: " + s1.peek());
        System.out.println("Popped: " + s1.pop());

        MyStack<String> s2 = new MyStack<>();

        s2.push("Java");
        s2.push("Python");

        System.out.println("Top: " + s2.peek());
        System.out.println("Popped: " + s2.pop());
    }
}