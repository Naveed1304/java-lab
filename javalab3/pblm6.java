abstract class Employee {
    protected int id;
    protected String name;

    Employee(int i, String n) {
        id = i;
        name = n;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    double monthlySalary;

    PermanentEmployee(int i, String n, double s) {
        super(i, n);
        monthlySalary = s;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }

    double calculateSalary(double bonus) {
        return monthlySalary + bonus;
    }
}

class ContractEmployee extends Employee {
    int hours;
    double rate;

    ContractEmployee(int i, String n, int h, double r) {
        super(i, n);
        hours = h;
        rate = r;
    }

    @Override
    double calculateSalary() {
        return hours * rate;
    }
}

class CommissionEmployee extends Employee {
    double sales;
    double commission;

    CommissionEmployee(int i, String n, double s, double c) {
        super(i, n);
        sales = s;
        commission = c;
    }

    @Override
    double calculateSalary() {
        return sales * commission / 100;
    }
}

public class pblm6 {
    public static void main(String[] args) {

        Employee[] employees = {
            new PermanentEmployee(101, "Aamir", 50000),
            new ContractEmployee(102, "Sara", 100, 500),
            new CommissionEmployee(103, "Ali", 100000, 10)
        };

        System.out.println("Employee Payroll Report");

        for (Employee e : employees) {
            e.display();
            System.out.println();
        }

        PermanentEmployee p =
            new PermanentEmployee(104, "Rahul", 50000);

        System.out.println(
            "Salary with Bonus: " + p.calculateSalary(5000)
        );
    }
}

