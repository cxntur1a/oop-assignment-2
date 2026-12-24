public class ElectricCar extends Car {
    private int batteryKWh;

    public ElectricCar(String brand, int year, int doors, int batteryKWh) {
        super(brand, year, doors, "Electric");
        this.batteryKWh = batteryKWh;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " electric car: the motor powers on silently.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric car: the motor powers off.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Battery: " + batteryKWh + " kWh");
    }
}