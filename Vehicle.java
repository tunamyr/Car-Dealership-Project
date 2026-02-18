package dealership;

public abstract class Vehicle {
    private String make;
    private String model;
    private double price;
    private static int totalVehicles = 0;

    public Vehicle(String make, String model, double price) {
        this.make = make;
        this.model = model;
        this.price = price;
        totalVehicles++;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public static int getTotalVehicles() {
        return totalVehicles;
    }

    public abstract String getDetails();
}
