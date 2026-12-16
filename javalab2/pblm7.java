import java.util.PriorityQueue;
import java.util.Comparator;

class Patient {
    int id, priority, arrival;
    String name;

    Patient(int i, String n, int p, int a) {
        id = i;
        name = n;
        priority = p;
        arrival = a;
    }
}

public class pblm7 {
    public static void main(String[] args) {

        PriorityQueue<Patient> queue = new PriorityQueue<>(
            Comparator.comparingInt((Patient p) -> p.priority)
                      .thenComparingInt(p -> p.arrival)
        );

        queue.add(new Patient(1, "Patient A", 1, 1));
        queue.add(new Patient(2, "Patient B", 2, 2));
        queue.add(new Patient(3, "Patient C", 1, 3));
        queue.add(new Patient(4, "Patient D", 3, 4));

        System.out.println("Patient Processing Order:");

        while (!queue.isEmpty()) {
            Patient p = queue.poll();

            System.out.println(
                p.name + " - Priority " + p.priority
            );
        }
    }
}