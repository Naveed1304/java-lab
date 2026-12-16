interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionPrinter implements Printable, Scannable {
    public void print() {
        System.out.println("Printing document...");
    }

    public void scan() {
        System.out.println("Scanning document...");
    }
}

class BasicPrinter implements Printable {
    public void print() {
        System.out.println("Basic printer is printing...");
    }
}

public class pblm4 {
    public static void main(String[] args) {
        MultiFunctionPrinter m = new MultiFunctionPrinter();
        BasicPrinter b = new BasicPrinter();

        m.print();
        m.scan();

        b.print();
    }
}