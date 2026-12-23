public class Main {
    public static void main(String[] args) {
        // Create vehicles
        Car car = new Car("Toyota", 2020, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);

        // Create drivers
        Driver driver1 = new Driver("Ali", "KZ12345");
        Driver driver2 = new Driver("Dana", "KZ67890");

        // Assign drivers to vehicles (driver1 has two vehicles)
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        // Store all vehicles in an array
        Vehicle[] vehicles = {car, motorcycle, truck};

        // Call the methods of each vehicle
        System.out.println("=== Vehicles ===");
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }

        // Display the driver of each vehicle
        System.out.println("=== Drivers ===");
        for (Vehicle vehicle : vehicles) {
            vehicle.displayInfo();
            Driver driver = vehicle.getDriver();
            if (driver != null) { // the vehicle may have no driver
                driver.displayDriverInfo();
            } else {
                System.out.println("No driver assigned");
            }
            System.out.println();
        }
    }
}
