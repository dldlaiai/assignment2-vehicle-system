public class Truck extends Vehicle {
    private double capacity;
    int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " Truck (" + capacity + "t capacity, " + numAxles + " axles): Heavy diesel engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " Truck: Engine stopped with air brake hiss.");
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
