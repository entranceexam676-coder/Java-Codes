abstract class Vehicle {
    abstract void run();
    void fuel() {
        System.out.println("Fueling vehicle");
    }
}

class Bike extends Vehicle {

    void run() {
        System.out.println("Bike is running");
    }
}

public class abstractt {

    public static void main(String[] args) {
        Vehicle v = new Bike();
        v.run();
        v.fuel();

        Bike b = new Bike();
        b.fuel();
        b.run();
    }
}
