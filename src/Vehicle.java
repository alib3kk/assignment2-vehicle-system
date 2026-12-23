public abstract class Vehicle {
    private String brand;
    private int year;
    // the driver is created outside, one driver can be used by several vehicles
    private Driver driver;

    public Vehicle(String brand, int year) {
        if (brand == null) {
            brand = "Unknown";
        }
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    public void displayDriverInfo() {
        if (!hasDriver()) {
            System.out.println("No driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    // no modifier: visible only inside the package
    boolean hasDriver() {
        return driver != null;
    }

    // protected: subclasses use it in their messages
    protected String getBrand() {
        return brand;
    }
}
