public abstract class Vehicle {
    protected String brand;   // used directly by subclasses
    private int year;         // read through getYear()

    private Driver driver;    // may be null until assigned

    protected Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    /** Prints the brand and year. Subclasses extend it with their own details. */
    public void displayInfo() {
        System.out.println(vehicleType() + ": " + brand + " (" + year + ")");
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /** Null-safe: a vehicle without a driver is reported, not crashed on. */
    public void displayDriver() {
        System.out.print(vehicleType() + " " + brand + " -> ");
        if (driver == null) {
            System.out.println("no driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    public int getYear() {
        return year;
    }

    // Default (package-private) access: visible only inside the same package
    String vehicleType() {
        return getClass().getSimpleName();
    }
}
