package dealership;

import javax.swing.SwingUtilities;

public class DealershipMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DealershipGUI().createGUI());
//        System.out.println("Total vehicles created: " + Vehicle.getTotalVehicles());

    }
}
