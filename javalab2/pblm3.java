class Employee {
    private int id;
    private String name;
    private double basicSalary;

    Employee(int i, String n, double s) {
        id = i;
        name = n;
        basicSalary = s;
    }

    double grossSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
        double bonus = 0;

        if (basicSalary > 50000)
            bonus = basicSalary * 0.05;

        return basicSalary + hra + da + bonus;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Gross Salary: " + grossSalary());
    }

    static Employee compare(Employee e1, Employee e2) {
        if (e1.grossSalary() > e2.grossSalary())
            return e1;
        else
            return e2;
    }
}

public class pblm3 {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Aamir", 40000);
        Employee e2 = new Employee(102, "Sara", 60000);
        Employee e3 = new Employee(103, "Ali", 50000);

        e1.display();
        System.out.println();

        e2.display();
        System.out.println();

        e3.display();

        System.out.println("\nEmployee with Higher Salary:");
        Employee higher = Employee.compare(e1, e2);
        higher.display();
    }
}

