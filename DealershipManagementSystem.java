package dealership;

import java.util.*;

public class DealershipManagementSystem {
    protected static ArrayList<Vehicle> inventory = new ArrayList<>();
    protected static Map<String, Owner> owners = new HashMap<>();

    // Add Vehicle with Owner
    public void addVehicle(Vehicle vehicle, Owner owner) {
        inventory.add(vehicle);
        owners.put(vehicle.getMake() + " " + vehicle.getModel(), owner);
    }

    /// Display Inventory with Owners
    public String displayInventory() {
        if (inventory.isEmpty()) {
            return "No vehicles in inventory.";
        }
        StringBuilder result = new StringBuilder();
        for (Vehicle vehicle : inventory) {
            Owner owner = owners.get(vehicle.getMake() + " " + vehicle.getModel());
            result.append(vehicle.getDetails())
                  .append("\n").append(owner != null ? owner.toString() : "No Owner Assigned")
                  .append("\n\n");
        }
        return result.toString();
    }

    // Search Vehicle
    public Vehicle searchVehicle(String make, String model) {
        for (Vehicle vehicle : inventory) {
            if (vehicle.getMake().equalsIgnoreCase(make) && vehicle.getModel().equalsIgnoreCase(model)) {
                return vehicle;
            }
        }
        return null;
    }

    // Delete Vehicle
    public boolean deleteVehicle(String make, String model) {
        Iterator<Vehicle> iterator = inventory.iterator();
        while (iterator.hasNext()) {
            Vehicle vehicle = iterator.next();
            if (vehicle.getMake().equalsIgnoreCase(make) && vehicle.getModel().equalsIgnoreCase(model)) {
                iterator.remove();
                owners.remove(make + " " + model);
                return true;
            }
        }
        return false;
    }

    // Calculate Total Value
   public double calculateTotalValue() {
        double totalValue = 0;
        for (Vehicle vehicle : inventory) {
            totalValue += vehicle.getPrice();
        }
        return totalValue;
    }
}
