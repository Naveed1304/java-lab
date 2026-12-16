class Account {
    protected int accountNo;
    protected double balance;

    Account(int a, double b) {
        accountNo = a;
        balance = b;
    }

    void deposit(double amount) {
        deposit(amount, "General Deposit");
    }

    void deposit(double amount, String description) {
        if (amount > 0) {
            balance += amount;
            System.out.println(description + " Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Invalid Withdrawal");
        }
    }

    double calculateInterest() {
        return 0;
    }

    void display() {
        System.out.println("Account Number: " + accountNo);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int a, double b) {
        super(a, b);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= 1000) {
            balance -= amount;
            System.out.println("Savings Withdrawal Successful");
        } else {
            System.out.println("Minimum Balance Required: 1000");
        }
    }

    @Override
    double calculateInterest() {
        return balance * 0.05;
    }
}

class CurrentAccount extends Account {

    CurrentAccount(int a, double b) {
        super(a, b);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance + 5000) {
            balance -= amount;
            System.out.println("Current Account Withdrawal Successful");
        } else {
            System.out.println("Overdraft Limit Exceeded");
        }
    }
}

public class pblm5 {
    public static void main(String[] args) {

        Account[] accounts = {
            new SavingsAccount(101, 10000),
            new CurrentAccount(102, 5000)
        };

        accounts[0].deposit(2000, "Salary Deposit");
        accounts[0].withdraw(3000);

        accounts[1].deposit(1000);
        accounts[1].withdraw(7000);

        for (Account a : accounts) {
            a.display();
            System.out.println("Interest: " + a.calculateInterest());
            System.out.println();
        }
    }
}

