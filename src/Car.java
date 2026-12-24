// Car is a subclass of Vehicle
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // call the Vehicle constructor
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    void startEngine() {
        System.out.println("Car " + brand + " (" + doors + " doors, " + fuelType + "): engine started");
    }

    @Override
    void stopEngine() {
        System.out.println("Car " + brand + ": engine stopped");
    }
}
