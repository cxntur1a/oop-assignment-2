public class Truck extends Vehicle {
    private double capacity;   // in tonnes
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: the diesel engine rumbles to life.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: the diesel engine shuts down.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Capacity: " + capacity + " t, axles: " + numAxles);
    }
}