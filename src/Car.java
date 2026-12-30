/** A car. */
public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors < 2 || doors > 5) {
            throw new IllegalArgumentException("a car must have 2-5 doors");
        }
        if (fuelType == null || fuelType.isBlank()) {
            throw new IllegalArgumentException("a car must have a fuel type");
        }
        this.doors = doors;
        this.fuelType = fuelType.trim();
    }

    @Override
    public void startEngine() {
        if (turnEngineOn()) {
            System.out.println("Car " + getBrand() + ": key turned, the " + fuelType + " engine started");
        } else {
            System.out.println("Car " + getBrand() + ": the engine is already running");
        }
    }

    @Override
    public void stopEngine() {
        if (turnEngineOff()) {
            System.out.println("Car " + getBrand() + ": key turned back, the engine stopped");
        } else {
            System.out.println("Car " + getBrand() + ": the engine is already off");
        }
    }

    @Override
    String getType() {
        return "Car";
    }

    @Override
    protected String getDetails() {
        return doors + " doors, " + fuelType;
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}
