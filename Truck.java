package dealership;

public class Truck extends Vehicle {
    private double payloadCapacity; // in tons

    public Truck(String make, String model, double price, double payloadCapacity) {
        super(make, model, price);
        this.payloadCapacity = payloadCapacity;
    }

    @Override
    public String getDetails() {
        return "Truck: " + getMake() + ", Model: " + getModel() + ", Payload: " + payloadCapacity + " tons, Price: $" + getPrice();
    }
}
