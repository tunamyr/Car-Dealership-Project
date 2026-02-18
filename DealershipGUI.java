//ilk

package dealership;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DealershipGUI {
    private DealershipManagementSystem dealership = new DealershipManagementSystem();

    public void createGUI() {
        JFrame mainFrame = new JFrame("Car Dealership System");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 600);
        mainFrame.setLayout(new FlowLayout());

        // Vehicle Components
        JLabel makeLabel = new JLabel("Make:");
        JTextField makeField = new JTextField(15);

        JLabel modelLabel = new JLabel("Model:");
        JTextField modelField = new JTextField(15);

        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField(10);

        JLabel seatsLabel = new JLabel("Seats (Car):");
        JTextField seatsField = new JTextField(5);

        JLabel payloadLabel = new JLabel("Payload (Truck):");
        JTextField payloadField = new JTextField(5);

        JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Car", "Truck"});

        // Owner Components
        JLabel ownerNameLabel = new JLabel("Owner Name:");
        JTextField ownerNameField = new JTextField(15);

        JLabel ownerContactLabel = new JLabel("Owner Contact:");
        JTextField ownerContactField = new JTextField(15);

        // Output Area
        JTextArea displayArea = new JTextArea(15, 60);
        displayArea.setEditable(false);

        // Buttons
        JButton addButton = new JButton("Add");
        JButton displayButton = new JButton("Display Inventory");
        JButton searchButton = new JButton("Search Vehicle");
        JButton deleteButton = new JButton("Delete Vehicle");
        JButton totalValueButton = new JButton("Calculate Total Value");
        JButton totalVehiclesButton = new JButton("Calculate Total Vehicles");

        // Add Vehicle Button Action
        addButton.addActionListener(e -> {
            try {
                // Get Vehicle Details
                String make = makeField.getText();
                String model = modelField.getText();
                double price = Double.parseDouble(priceField.getText());
                String type = (String) typeComboBox.getSelectedItem();

                // Get Owner Details
                String ownerName = ownerNameField.getText();
                String ownerContact = ownerContactField.getText();

                // Validate Owner Info
                if (ownerName.isEmpty() || ownerContact.isEmpty()) {
                    displayArea.setText("Error: Please enter valid owner details.");
                    return;
                }

                Owner owner = new Owner(ownerName, ownerContact);

                // Add Vehicle Based on Type
                if (type.equals("Car")) {
                    int seats = Integer.parseInt(seatsField.getText());
                    dealership.addVehicle(new Car(make, model, price, seats), owner);
                    
                } else if (type.equals("Truck")) {
                    double payload = Double.parseDouble(payloadField.getText());
                    dealership.addVehicle(new Truck(make, model, price, payload), owner);
                }

                displayArea.setText("Vehicle and owner added successfully!");
            } catch (NumberFormatException ex) {
                displayArea.setText("Error: Please enter valid numeric values for price, seats, or payload.");
            } catch (Exception ex) {
                displayArea.setText("Error: " + ex.getMessage());
            }
        });

        // Display Inventory Button Action
        displayButton.addActionListener(e -> displayArea.setText(dealership.displayInventory()));
        


       /* // Search Vehicle Button Action
        searchButton.addActionListener(e -> {
            String make = makeField.getText();
            String model = modelField.getText();
            String result = dealership.searchVehicle(make, model);
            displayArea.setText(result != null ? result : "Vehicle not found!");
        });*/
        
        // Search Button Action
        searchButton.addActionListener(e -> {
            String make = makeField.getText();
            String model = modelField.getText();
            Vehicle vehicle = dealership.searchVehicle(make, model);
            if (vehicle != null) {
                displayArea.setText(vehicle.getDetails());
            } else {
                displayArea.setText("Vehicle not found!");
            }
        });
        

        // Delete Vehicle Button Action
        deleteButton.addActionListener(e -> {
            String make = makeField.getText();
            String model = modelField.getText();
            boolean isDeleted = dealership.deleteVehicle(make, model);
            displayArea.setText(isDeleted ? "Vehicle deleted successfully!" : "Vehicle not found!");
        });

        // Calculate Total Value Button Action
        totalValueButton.addActionListener(e -> {
            double totalValue = dealership.calculateTotalValue();
            displayArea.setText("Total Inventory Value: $" + totalValue);
        });
        
        //Calculate Total vehicle number button
        totalVehiclesButton.addActionListener(e-> {
        	 int totalVehicles = Vehicle.getTotalVehicles();
             displayArea.setText("\n\nTotal Vehicles: " + totalVehicles);
        });

        // GUI Layout
        mainFrame.add(makeLabel);
        mainFrame.add(makeField);
        mainFrame.add(modelLabel);
        mainFrame.add(modelField);
        mainFrame.add(priceLabel);
        mainFrame.add(priceField);
        mainFrame.add(typeComboBox);
        mainFrame.add(seatsLabel);
        mainFrame.add(seatsField);
        mainFrame.add(payloadLabel);
        mainFrame.add(payloadField);
        mainFrame.add(ownerNameLabel);
        mainFrame.add(ownerNameField);
        mainFrame.add(ownerContactLabel);
        mainFrame.add(ownerContactField);
        mainFrame.add(addButton);
        mainFrame.add(displayButton);
        mainFrame.add(searchButton);
        mainFrame.add(deleteButton);
        mainFrame.add(totalValueButton);
        mainFrame.add(totalVehiclesButton);

        mainFrame.add(new JScrollPane(displayArea));

        mainFrame.setVisible(true);
    }
}
