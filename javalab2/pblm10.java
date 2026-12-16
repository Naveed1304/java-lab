import java.util.HashMap;

class Product {
    int id;
    String name;
    double price;

    Product(int i, String n, double p) {
        id = i;
        name = n;
        price = p;
    }
}

class CartItem {
    Product product;
    int quantity;

    CartItem(Product p, int q) {
        product = p;
        quantity = q;
    }

    double getAmount() {
        return product.price * quantity;
    }
}

class ShoppingCart {
    private HashMap<Integer, CartItem> cart = new HashMap<>();

    void addProduct(Product p, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid Quantity.");
            return;
        }

        if (cart.containsKey(p.id)) {
            cart.get(p.id).quantity += quantity;
        } else {
            cart.put(p.id, new CartItem(p, quantity));
        }
    }

    void updateQuantity(int id, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid Quantity.");
            return;
        }

        if (cart.containsKey(id)) {
            cart.get(id).quantity = quantity;
        } else {
            System.out.println("Product Not Found.");
        }
    }

    void removeProduct(int id) {
        cart.remove(id);
    }

    void displayCart() {

        double subtotal = 0;

        System.out.println("Product       Quantity       Amount");

        for (CartItem item : cart.values()) {

            double amount = item.getAmount();
            subtotal += amount;

            System.out.printf(
                "%-14s %-14d %.2f%n",
                item.product.name,
                item.quantity,
                amount
            );
        }

        double discount = 0;

        if (subtotal >= 5000)
            discount = subtotal * 0.10;
        else if (subtotal >= 1000)
            discount = subtotal * 0.05;

        System.out.println("--------------------------------------");
        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Discount: %.2f%n", discount);
        System.out.printf("Final Amount: %.2f%n", subtotal - discount);
    }
}

public class pblm10 {
    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

        Product p1 = new Product(101, "Keyboard", 800);
        Product p2 = new Product(102, "Mouse", 700);

        cart.addProduct(p1, 2);
        cart.addProduct(p2, 1);

        cart.displayCart();
    }
}