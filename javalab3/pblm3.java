class Vehicle {

    double calculateRent(int days) {
        return days * 1000;
    }
}

class Car extends Vehicle {

    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + 500;
    }
}

class LuxuryCar extends Car {

    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + 2000;
    }
}

public class pblm3 {
    public static void main(String[] args) {

        Vehicle v = new Vehicle();
        Vehicle c = new Car();
        Vehicle l = new LuxuryCar();

        Vehicle[] vehicles = {v, c, l};

        for (Vehicle vehicle : vehicles) {
            System.out.println(
                "Rent: " + vehicle.calculateRent(5)
            );
        }
    }
}

