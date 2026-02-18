package dealership;

public class Car extends Vehicle {
    private int numberOfSeats;

    public Car(String make, String model, double price, int numberOfSeats) {
        super(make, model, price);
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public String getDetails() {
        return "Car: " + getMake() + ", Model: " + getModel() + ", Seats: " + numberOfSeats + ", Price: $" + getPrice();
    }
}
