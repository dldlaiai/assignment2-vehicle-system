public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        String sidecarStatus = hasSidecar ? "with sidecar" : "without sidecar";
        System.out.println(brand + " Motorcycle (" + sidecarStatus + "): Engine roared to life.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " Motorcycle: Engine shut down.");
    }

    public boolean isHasSidecar() {
        return hasSidecar;
    }
}

