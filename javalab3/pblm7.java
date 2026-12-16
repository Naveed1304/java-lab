class Animal {

    Animal reproduce() {
        System.out.println("Animal Reproduces");
        return new Animal();
    }

    void display(String name) {
        System.out.println("Animal Name: " + name);
    }

    void display(int age) {
        System.out.println("Animal Age: " + age);
    }
}

class Dog extends Animal {

    @Override
    Dog reproduce() {
        System.out.println("Dog Reproduces");
        return new Dog();
    }
}

public class pblm7 {
    public static void main(String[] args) {

        Animal a = new Dog();
        Dog d = new Dog();

        Animal result1 = a.reproduce();
        Dog result2 = d.reproduce();

        a.display("Tiger");
        a.display(5);

        d.display("Tommy");
        d.display(3);
    }
}

