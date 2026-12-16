import java.util.ArrayList;
import java.util.HashMap;

class Course {
    String code, name;
    int capacity;

    Course(String c, String n, int cap) {
        code = c;
        name = n;
        capacity = cap;
    }
}

class Student {
    String id, name;

    Student(String i, String n) {
        id = i;
        name = n;
    }
}

public class pblm8 {

    static HashMap<String, Course> courses = new HashMap<>();
    static HashMap<String, ArrayList<Student>> registrations = new HashMap<>();

    static void addCourse(Course c) {
        courses.put(c.code, c);
        registrations.put(c.code, new ArrayList<>());
    }

    static void registerStudent(String code, Student s) {

        if (!courses.containsKey(code)) {
            System.out.println("Course not found.");
            return;
        }

        ArrayList<Student> list = registrations.get(code);

        for (Student st : list) {
            if (st.id.equals(s.id)) {
                System.out.println("Already Registered.");
                return;
            }
        }

        if (list.size() >= courses.get(code).capacity) {
            System.out.println("Course is Full.");
            return;
        }

        list.add(s);
        System.out.println("Registration Successful.");
    }

    static void displayStudents(String code) {

        if (!courses.containsKey(code)) {
            System.out.println("Course not found.");
            return;
        }

        System.out.println("Students in " + courses.get(code).name);

        for (Student s : registrations.get(code)) {
            System.out.println(s.id + " " + s.name);
        }
    }

    public static void main(String[] args) {

        addCourse(new Course("C101", "Java", 2));
        addCourse(new Course("C102", "Python", 3));

        registerStudent("C101", new Student("101", "Aamir"));
        registerStudent("C101", new Student("102", "Sara"));
        registerStudent("C101", new Student("101", "Aamir"));

        displayStudents("C101");
    }
}

