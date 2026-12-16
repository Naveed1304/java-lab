import java.util.ArrayList;

public class pblm7 {
    public static void main(String[] args) {
        int num = 100;

        Integer obj = num;

        int value = obj;

        System.out.println("Primitive int: " + num);
        System.out.println("Integer Object: " + obj);
        System.out.println("Unboxed int: " + value);

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int sum = 0;

        for (int n : numbers) {
            sum += n;
        }

        double average = (double) sum / numbers.size();

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        String s1 = "123";
        int n1 = Integer.parseInt(s1);

        String s2 = "45.67";
        double n2 = Double.parseDouble(s2);

        String s3 = Integer.toString(500);

        System.out.println("Parsed Integer: " + n1);
        System.out.println("Parsed Double: " + n2);
        System.out.println("Integer to String: " + s3);
    }
}