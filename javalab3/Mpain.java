class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor executed");
    }
}

class Employee extends Person {
    int employeeId;
    double salary;

    Employee(String name, int age, int employeeId, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
        System.out.println("Employee constructor executed");
    }
}

class Developer extends Employee {
    String language;
    String projectName;

    Developer(String name, int age, int employeeId, double salary,
              String language, String projectName) {
        super(name, age, employeeId, salary);
        this.language = language;
        this.projectName = projectName;
        System.out.println("Developer constructor executed");
    }

    void display() {
        System.out.println("\n--- Developer Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Language: " + language);
        System.out.println("Project: " + projectName);
    }
}

public class Mpain {
    public static void main(String[] args) {
        Developer d = new Developer(
            "Aman", 22, 101, 50000, "Java", "Library System"
        );

        d.display();
    }
}