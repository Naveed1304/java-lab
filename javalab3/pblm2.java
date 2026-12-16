class Calculator {
    void calculate(int a, int b) {
        System.out.println("int, int: " + (a + b));
    }

    void calculate(double a, double b) {
        System.out.println("double, double: " + (a + b));
    }

    void calculate(long a, long b) {
        System.out.println("long, long: " + (a + b));
    }

    void calculate(int a, double b) {
        System.out.println("int, double: " + (a + b));
    }

    void calculate(int a, long b) {
        System.out.println("int, long: " + (a + b));
    }
}

public class pblm2 {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        c.calculate(10, 20);
        c.calculate(10L, 20L);
        c.calculate(10.5f, 20.5f);
        c.calculate(10, 20.5);
        c.calculate(10, 20L);
        c.calculate(10, 20.5f);
    }
}