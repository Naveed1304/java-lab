interface Payment {
    void makePayment(double amount);
    void generateReceipt();
}

class CreditCardPayment implements Payment {
    public void makePayment(double amount) {
        System.out.println("Paid Rs. " + amount + " using Credit Card.");
    }

    public void generateReceipt() {
        System.out.println("Credit Card payment receipt generated.");
    }
}

class UPIPayment implements Payment {
    public void makePayment(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI.");
    }

    public void generateReceipt() {
        System.out.println("UPI payment receipt generated.");
    }
}

class CashPayment implements Payment {
    public void makePayment(double amount) {
        System.out.println("Paid Rs. " + amount + " using Cash.");
    }

    public void generateReceipt() {
        System.out.println("Cash payment receipt generated.");
    }
}

public class pblm2
 {
    public static void main(String[] args) {
        Payment p;

        p = new CreditCardPayment();
        p.makePayment(5000);
        p.generateReceipt();

        p = new UPIPayment();
        p.makePayment(2000);
        p.generateReceipt();

        p = new CashPayment();
        p.makePayment(1000);
        p.generateReceipt();
    }
}

