class Vehicle {
    double calculateRent(int days) {
        return days * 1000.0;
    }
}

class Car extends Vehicle {
    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + 500.0;
    }
}

class LuxuryCar extends Car {
    @Override
    double calculateRent(int days) {
        return days * 3000.0;
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle(),
            new Car(),
            new LuxuryCar()
        };

        for (Vehicle v : vehicles) {
            System.out.println(
                "Rent for 3 days: Rs. " + v.calculateRent(3)
            );
        }
    }
}