class A {
    void show(Object x) {
        System.out.println("A-Object");
    }
}

class B extends A {

    @Override
    void show(Object x) {
        System.out.println("B-Object");
    }

    void show(String x) {
        System.out.println("B-String");
    }
}

public class pblm4 {
    public static void main(String[] args) {

        A a = new B();

        String s = "Hello";
        Object obj = "Java";

        a.show(s);
        a.show(obj);
        a.show(null);
    }
}