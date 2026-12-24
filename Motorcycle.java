public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle: kick-start, the engine roars.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle: the kill switch stops the engine.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
