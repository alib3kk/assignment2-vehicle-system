// Student: Dochshanov Alibek, BDA-2606
public class Main {
    public static void main(String[] args) {
        Driver aidar = new Driver("Aidar Serikov", "KZ123456");
        Driver dana = new Driver("Dana Omarova", "KZ654321");

        Car car = new Car("Toyota", 2020, 4, "petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("KamAZ", 2017, 15.0, 3);

        // Aidar drives two vehicles
        car.assignDriver(aidar);
        moto.assignDriver(aidar);
        truck.assignDriver(dana);

        Vehicle[] vehicles = {car, moto, truck};

        for (Vehicle v : vehicles) {
            if (v == null) {
                continue;
            }
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.displayDriverInfo();
            System.out.println();
        }
    }
}
