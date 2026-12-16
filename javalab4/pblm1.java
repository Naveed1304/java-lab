abstract class Employee {
    String name;
    int employeeId;

    Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    double basicSalary, hra, da;

    PermanentEmployee(String name, int id, double basic, double hra, double da) {
        super(name, id);
        this.basicSalary = basic;
        this.hra = hra;
        this.da = da;
    }

    double calculateSalary() {
        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {
    double hoursWorked, hourlyRate;

    ContractEmployee(String name, int id, double hours, double rate) {
        super(name, id);
        this.hoursWorked = hours;
        this.hourlyRate = rate;
    }

    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class pblm1 {
    public static void main(String[] args) {
        Employee e1 = new PermanentEmployee("Ali", 101, 30000, 5000, 3000);
        Employee e2 = new ContractEmployee("Ahmed", 102, 100, 200);

        e1.displayDetails();
        System.out.println();

        e2.displayDetails();
    }
}

