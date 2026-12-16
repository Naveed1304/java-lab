import java.util.HashMap;

class Product {
    int id, quantity;
    String name;
    double price;

    Product(int i, String n, double p, int q) {
        id = i;
        name = n;
        price = p;
        quantity = q;
    }

    void display() {
        System.out.println(id + " " + name + " " + price + " " + quantity);
    }
}

public class pblm5 {
    public static void main(String[] args) {
        HashMap<Integer, Product> catalogue = new HashMap<>();

        catalogue.put(101, new Product(101, "Laptop", 50000, 10));
        catalogue.put(102, new Product(102, "Mouse", 500, 20));

        int id = 103;

        if (!catalogue.containsKey(id)) {
            catalogue.put(id, new Product(103, "Keyboard", 1000, 15));
        }

        System.out.println("Searching Product:");

        if (catalogue.containsKey(101))
            catalogue.get(101).display();

        System.out.println("\nUpdating Price:");

        if (catalogue.containsKey(102))
            catalogue.get(102).price = 700;

        catalogue.remove(103);

        System.out.println("\nAll Products:");

        for (Product p : catalogue.values()) {
            p.display();
        }
    }
}

