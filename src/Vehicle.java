import java.time.Year;

/** Any vehicle. It cannot be created directly, only as a Car, Motorcycle or Truck. */
public abstract class Vehicle {
    private static final int FIRST_CAR_YEAR = 1886;

    private final String brand;
    private final int year;
    private final Engine engine; // composition: the engine is created with the vehicle
    private Driver driver;       // aggregation: null means "no driver yet"

    protected Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("a vehicle must have a brand");
        }
        int nextYear = Year.now().getValue() + 1;
        if (year < FIRST_CAR_YEAR || year > nextYear) {
            throw new IllegalArgumentException("the year must be " + FIRST_CAR_YEAR + "-" + nextYear);
        }
        this.brand = brand.trim();
        this.year = year;
        this.engine = new Engine();
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    /** The name of the vehicle type, for example "Car". */
    abstract String getType();

    /** The fields that only this kind of vehicle has. */
    protected abstract String getDetails();

    /** Shows the information that every vehicle has, then its own details. */
    public void displayInfo() {
        String state = engine.isRunning() ? "running" : "off";
        String driverName = (driver == null) ? "none" : driver.getName();
        System.out.println(getType() + " " + brand + " (" + year + "): " + getDetails()
                + ", engine " + state + ", driver " + driverName);
    }

    /** Shows the driver, or a message if the vehicle has no driver. */
    public void displayDriverInfo() {
        System.out.print(getType() + " " + brand + " -> ");
        if (driver == null) {
            System.out.println("no driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    // The subclasses use these two methods to start and stop the shared engine
    protected boolean turnEngineOn() {
        return engine.start();
    }

    protected boolean turnEngineOff() {
        return engine.stop();
    }

    /** null removes the driver from the vehicle. */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public boolean isEngineRunning() {
        return engine.isRunning();
    }
}
