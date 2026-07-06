public class Car {

    String model;
    double price;

    Car(String model, double price) {
        this.model = model;
        this.price = price;
    }

    static Car createCar() {
        return new Car("BMW", 4500000);
    }

    void display() {
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Car c = createCar();
        c.display();
    }
}