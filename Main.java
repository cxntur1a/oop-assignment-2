public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Ural", 2019, true);
        Truck truck = new Truck("Volvo", 2021, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2024, 4, 75);

        Driver aigerim = new Driver("Aigerim Sadykova", "KZ-104582");
        Driver daniyar = new Driver("Daniyar Akhmetov", "KZ-238917");

        // One driver can be assigned to several vehicles
        car.setDriver(aigerim);
        electricCar.setDriver(aigerim);
        truck.setDriver(daniyar);

        motorcycle.setDriver(daniyar);

        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        System.out.println("=== Vehicles ===");
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }

        System.out.println("=== Drivers ===");
        for (Vehicle vehicle : vehicles) {
            vehicle.displayDriver();
        }
    }
}