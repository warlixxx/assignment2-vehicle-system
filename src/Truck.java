// Truck is a subclass of Vehicle
public class Truck extends Vehicle {
    private double capacity; // in tons
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year); // call the Vehicle constructor
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    void startEngine() {
        System.out.println("Truck " + brand + " (" + capacity + " tons, " + numAxles + " axles): engine started");
    }

    @Override
    void stopEngine() {
        System.out.println("Truck " + brand + ": engine stopped");
    }
}
