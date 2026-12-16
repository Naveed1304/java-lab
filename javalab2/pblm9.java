import java.util.ArrayList;
import java.util.Comparator;

class Employee {
    int id;
    String name, department;
    double salary;

    Employee(int i, String n, String d, double s) {
        id = i;
        name = n;
        department = d;
        salary = s;
    }

    void display() {
        System.out.println(id + " " + name + " " + department + " " + salary);
    }
}

public class pblm9{
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Aamir", "IT", 50000));
        employees.add(new Employee(102, "Sara", "HR", 60000));
        employees.add(new Employee(103, "Ali", "IT", 45000));
        employees.add(new Employee(104, "John", "Sales", 70000));
        employees.add(new Employee(105, "Rahul", "HR", 55000));

        System.out.println("Salary in Ascending Order:");

        employees.sort(Comparator.comparingDouble(e -> e.salary));

        for (Employee e : employees)
            e.display();

        System.out.println("\nName in Alphabetical Order:");

        employees.sort(Comparator.comparing(e -> e.name));

        for (Employee e : employees)
            e.display();

        System.out.println("\nEmployees in IT Department:");

        for (Employee e : employees) {
            if (e.department.equalsIgnoreCase("IT"))
                e.display();
        }

        System.out.println("\nTop Three Highest Paid Employees:");

        employees.sort(
            Comparator.comparingDouble((Employee e) -> e.salary).reversed()
        );

        for (int i = 0; i < 3 && i < employees.size(); i++) {
            employees.get(i).display();
        }
    }
}

