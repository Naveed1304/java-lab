import java.util.ArrayList;

class Payment {
    protected int transactionId;
    protected double amount;

    Payment(int id, double a) {
        transactionId = id;
        amount = a;
    }

    void processPayment() {
        if (amount <= 0) {
            System.out.println("Invalid Payment Amount");
        } else {
            System.out.println("Processing Payment");
        }
    }

    void processPayment(String reference) {
        System.out.println("Transaction Reference: " + reference);
        processPayment();
    }
}

class CreditCardPayment extends Payment {

    CreditCardPayment(int id, double a) {
        super(id, a);
    }

    @Override
    void processPayment() {
        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        System.out.println("Credit Card Payment Successful");
        System.out.println("Amount: " + amount);
    }
}

class UPIPayment extends Payment {

    UPIPayment(int id, double a) {
        super(id, a);
    }

    @Override
    void processPayment() {
        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        System.out.println("UPI Payment Successful");
        System.out.println("Amount: " + amount);
    }
}

class NetBankingPayment extends Payment {

    NetBankingPayment(int id, double a) {
        super(id, a);
    }

    @Override
    void processPayment() {
        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        System.out.println("Net Banking Payment Successful");
        System.out.println("Amount: " + amount);
    }
}

public class pblm10 {
    public static void main(String[] args) {

        ArrayList<Payment> payments = new ArrayList<>();

        payments.add(new CreditCardPayment(101, 5000));
        payments.add(new UPIPayment(102, 2000));
        payments.add(new NetBankingPayment(103, 3000));

        System.out.println("Payment Transaction Summary");

        for (Payment p : payments) {
            System.out.println("\nTransaction ID: " + p.transactionId);

            p.processPayment("TXN-" + p.transactionId);
        }
    }
}

