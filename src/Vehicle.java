// Abstract superclass for all vehicles
public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver; // a vehicle has a driver

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Each subclass must implement these methods
    abstract void startEngine();

    abstract void stopEngine();

    // Prints the vehicle brand and year
    void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    // Assigns a driver to this vehicle
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }
}
