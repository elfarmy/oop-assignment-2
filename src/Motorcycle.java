/** A motorcycle, with or without a sidecar. */
public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        if (turnEngineOn()) {
            System.out.println("Motorcycle " + getBrand() + ": start button pressed, the engine roars");
        } else {
            System.out.println("Motorcycle " + getBrand() + ": the engine is already running");
        }
    }

    @Override
    public void stopEngine() {
        if (turnEngineOff()) {
            System.out.println("Motorcycle " + getBrand() + ": kill switch pressed, the engine stopped");
        } else {
            System.out.println("Motorcycle " + getBrand() + ": the engine is already off");
        }
    }

    @Override
    String getType() {
        return "Motorcycle";
    }

    @Override
    protected String getDetails() {
        return hasSidecar ? "with a sidecar" : "without a sidecar";
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }
}
