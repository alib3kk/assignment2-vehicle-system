public class Truck extends Vehicle {
    private double capacity; // in tons
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(getBrand() + " truck: diesel engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println(getBrand() + " truck: diesel engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, axles: " + numAxles);
    }
}
