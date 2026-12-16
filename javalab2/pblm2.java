class BankAccount {
    private int accountNo;
    private String name;
    private double balance;

    BankAccount(int a, String n) {
        accountNo = a;
        name = n;
        balance = 0;
    }

    BankAccount(int a, String n, double b) {
        accountNo = a;
        name = n;
        balance = b;
    }

    void deposit(double amount) {
        if (amount > 0)
            balance += amount;
        else
            System.out.println("Invalid Amount");
    }

    void withdraw(double amount) {
        if (amount <= 0)
            System.out.println("Invalid Amount");
        else if (amount > balance)
            System.out.println("Insufficient Balance");
        else
            balance -= amount;
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class pblm2
 {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, "Aamir");
        BankAccount a2 = new BankAccount(1002, "Sara", 5000);

        a1.deposit(2000);
        a2.withdraw(1500);

        a1.displayBalance();
        System.out.println();

        a2.displayBalance();
    }
}

