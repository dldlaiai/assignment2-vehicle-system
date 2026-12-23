public class Car extends Vehicle {
    private int doors;
    String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " Car (" + fuelType + ", " + doors + " doors): Engine started smoothly.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " Car: Engine turned off.");
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}

