/** A truck. The capacity is in tons. */
public class Truck extends Vehicle {
    private final double capacity;
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if (capacity <= 0 || capacity > 100) {
            throw new IllegalArgumentException("the capacity must be more than 0 and at most 100 tons");
        }
        if (numAxles < 2 || numAxles > 10) {
            throw new IllegalArgumentException("a truck must have 2-10 axles");
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        if (turnEngineOn()) {
            System.out.println("Truck " + getBrand() + ": the diesel engine warms up and starts");
        } else {
            System.out.println("Truck " + getBrand() + ": the engine is already running");
        }
    }

    @Override
    public void stopEngine() {
        if (turnEngineOff()) {
            System.out.println("Truck " + getBrand() + ": air brakes on, the engine stopped");
        } else {
            System.out.println("Truck " + getBrand() + ": the engine is already off");
        }
    }

    @Override
    String getType() {
        return "Truck";
    }

    @Override
    protected String getDetails() {
        return capacity + " t capacity, " + numAxles + " axles";
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
