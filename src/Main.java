/** Creates the vehicles and drivers and shows how they work together. */
public class Main {
    public static void main(String[] args) {
        // Task 2: drivers. Aliya drives two vehicles, so she is created only once.
        Driver aliya = new Driver("Aliya Nurlanovna", "KZ-AB-123456");
        Driver dias = new Driver("Dias Serikuly", "KZ-CD-654321");

        // Task 1: one car, one motorcycle and one truck, plus a car without a driver
        Car car = new Car("Toyota", 2020, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2018, true);
        Truck truck = new Truck("Volvo", 2015, 18.5, 3);
        Car newCar = new Car("Kia", 2024, 5, "hybrid");

        car.setDriver(aliya);
        motorcycle.setDriver(aliya);
        truck.setDriver(dias);
        // newCar gets no driver, to show that a missing driver does not crash the program

        // Task 3: all vehicles in one array
        Vehicle[] vehicles = {car, motorcycle, truck, newCar};

        // Task 4: the same three calls work for every kind of vehicle
        System.out.println("=== Vehicles ===");
        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }

        // Task 5: the driver of each vehicle
        System.out.println("=== Drivers ===");
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null) {
                vehicle.displayDriverInfo();
            }
        }
    }
}
