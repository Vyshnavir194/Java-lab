public class Vehicle {

    void run() {
        System.out.println("Vehicle is running");
    }

    public static void main(String[] args) {

        Vehicle v1 = new Bus();
        Vehicle v2 = new Truck();

        v1.run();
        v2.run();
    }
}

class Bus extends Vehicle {

    void run() {
        System.out.println("Bus is running on road");
    }
}

class Truck extends Vehicle {

    void run() {
        System.out.println("Truck is carrying goods");
    }
}