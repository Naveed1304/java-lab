class Student {
    private int rollNo;
    private String name;
    private int m1, m2, m3;

    public Student(int r, String n, int a, int b, int c) {
        rollNo = r;
        name = n;
        m1 = a;
        m2 = b;
        m3 = c;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int totalMarks() {
        return m1 + m2 + m3;
    }

    public double percentage() {
        return totalMarks() / 3.0;
    }

    public String grade() {
        double p = percentage();

        if (p >= 90)
            return "A";
        else if (p >= 75)
            return "B";
        else if (p >= 60)
            return "C";
        else
            return "D";
    }

    public void display() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + totalMarks() + " / 300");
        System.out.println("Percentage: " + percentage() + "%");
        System.out.println("Grade: " + grade());
    }
}

public class pblm1 {
    public static void main(String[] args) {
        Student s = new Student(101, "Aamir", 85, 80, 90);
        s.display();
    }
}

