public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota Camry", 2023, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2021, false);
        Truck truck = new Truck("Volvo FH16", 2022, 25.5, 4);

        Driver driver1 = new Driver("Alexey Smirnov", "KZ-984512");
        Driver driver2 = new Driver("Dana Kairatova", "KZ-773109");

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        System.out.println("=== Vehicle Management System Fleet Execution ===\n");
        for (Vehicle v : vehicles) {
            if (v != null) {
                v.startEngine();
                v.displayInfo();
                v.displayDriver();
                v.stopEngine();
                System.out.println("--------------------------------------------------");
            }
        }
    }
}

