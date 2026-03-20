
import java.util.ArrayList;
import java.util.InputMismatchException;
import javax.swing.JOptionPane;

/**
 *
 * @author BrandonSneyd
 */
public class TicketBooth {

    //1.2
    public static void main(String[] args) {

        try {

            String name = JOptionPane.showInputDialog("Please enter your name: ");

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error, Please Enter at Least 2 Characters");
                name = JOptionPane.showInputDialog("Please enter your name: ");

            }

            String destination = JOptionPane.showInputDialog("Please enter your destination: ");
            if (destination.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error, Please Enter at Least 2 Characters");
                destination = JOptionPane.showInputDialog("Please enter your destination: ");
            }

            String ticketClass = JOptionPane.showInputDialog("Please enter the ticket class (Economy/Business): ");
            if (ticketClass.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error, Please Enter at Least 2 Characters");
                ticketClass = JOptionPane.showInputDialog("Please enter the ticket class (Economy/Business): ");
            }

            if (!ticketClass.equalsIgnoreCase("Economy") || !ticketClass.equalsIgnoreCase("Business")) {
                JOptionPane.showMessageDialog(null, "Error, Please Enter Either Business or Economy");
                ticketClass = JOptionPane.showInputDialog("Please enter the ticket class (Economy/Business): ");
            }

            double basePrice = Double.parseDouble(JOptionPane.showInputDialog("Enter base price: "));
            String checkPrice = String.valueOf(basePrice);
            if (basePrice == 0) {
                JOptionPane.showMessageDialog(null, "Error, Please Enter a Valid Price Greater Than 0");
                basePrice = Double.parseDouble(JOptionPane.showInputDialog("Enter base price: "));
            } else if (checkPrice.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error, Please Enter At Least 2 Characters");
                basePrice = Double.parseDouble(JOptionPane.showInputDialog("Enter base price: "));
            }

            if (ticketClass.equalsIgnoreCase("Economy")) {
                basePrice = basePrice;
            } else if (ticketClass.equalsIgnoreCase("Business")) {
                basePrice = basePrice * 1.5;
            } else {
                System.out.println("Invalid Ticket Class");
            }

            TrainTicket t1 = new TrainTicket(name, destination, ticketClass, basePrice);
            t1.displayTicket();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid Input");

        }

        TrainTicket[] ticketList = new TrainTicket[3];

        try {
            for (int i = 0; i < ticketList.length; i++) {

                String name = JOptionPane.showInputDialog("Please enter your name: ");

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Error, Please Enter at Least 2 Characters");
                    name = JOptionPane.showInputDialog("Please enter your name: ");

                }

                String destination = JOptionPane.showInputDialog("Please enter your destination: ");
                if (destination.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Error, Please Enter at Least 2 Characters");
                    destination = JOptionPane.showInputDialog("Please enter your destination: ");
                }

                String ticketClass = JOptionPane.showInputDialog("Please enter the ticket class (Economy/Business): ");
                if (ticketClass.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Error, Please Enter at Least 2 Characters");
                    ticketClass = JOptionPane.showInputDialog("Please enter the ticket class (Economy/Business): ");
                }

                if (!ticketClass.equalsIgnoreCase("Economy") || !ticketClass.equalsIgnoreCase("Business")) {
                    JOptionPane.showMessageDialog(null, "Error, Please Enter Either Business or Economy");
                    ticketClass = JOptionPane.showInputDialog("Please enter the ticket class (Economy/Business): ");
                }

                double basePrice = Double.parseDouble(JOptionPane.showInputDialog("Enter base price: "));
                String checkPrice = String.valueOf(basePrice);
                if (basePrice == 0) {
                    JOptionPane.showMessageDialog(null, "Error, Please Enter a Valid Price Greater Than 0");
                    basePrice = Double.parseDouble(JOptionPane.showInputDialog("Enter base price: "));
                } else if (checkPrice.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Error, Please Enter At Least 2 Characters");
                    basePrice = Double.parseDouble(JOptionPane.showInputDialog("Enter base price: "));
                }

                if (ticketClass.equalsIgnoreCase("Economy")) {
                    basePrice = basePrice;
                } else if (ticketClass.equalsIgnoreCase("Business")) {
                    basePrice = basePrice * 1.5;
                } else {
                    System.out.println("Invalid Ticket Class");
                }

                ticketList[i] = new TrainTicket(name, destination, ticketClass, basePrice);
            }

            for (TrainTicket t : ticketList) {
                t.displayTicket();

            }
            
        } catch (InputMismatchException e) {
            JOptionPane.showMessageDialog(null, "Invalid Input");
        }

    }

}
