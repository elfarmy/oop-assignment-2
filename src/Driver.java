/**
 * A driver. A driver exists on its own and can drive several vehicles,
 * so a vehicle only refers to its driver (aggregation).
 */
public class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("a driver must have a name");
        }
        if (licenseNumber == null || licenseNumber.isBlank()) {
            throw new IllegalArgumentException("a driver must have a license number");
        }
        this.name = name.trim();
        this.licenseNumber = licenseNumber.trim();
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", license " + licenseNumber);
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}
