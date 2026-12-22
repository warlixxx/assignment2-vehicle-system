// Motorcycle is a subclass of Vehicle
public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year); // call the Vehicle constructor
        this.hasSidecar = hasSidecar;
    }

    @Override
    void startEngine() {
        String sidecar = hasSidecar ? "with sidecar" : "no sidecar";
        System.out.println("Motorcycle " + brand + " (" + sidecar + "): engine started");
    }

    @Override
    void stopEngine() {
        System.out.println("Motorcycle " + brand + ": engine stopped");
    }
}
