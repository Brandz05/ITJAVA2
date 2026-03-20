
import java.awt.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author BrandonSneyd
 */
public class TicketDB {

    Connection conn;
    Statement stmt;

    public TicketDB() {
        //Credentials
        String url = "jdbc:mysql://localhost:3306/TrainTicketDB";
        String user = "root"; //Default XAMPP user
        String password = ""; // Default XAMPP password is empty

        //1. Establish Connection
        try {
            conn = DriverManager.getConnection(url, user, password);
                

            System.out.println("Connection Successful!");

            // 2. Create a Statement
            stmt = conn.createStatement();

        } catch (SQLException e) {
            System.out.println("Something went wrong");
            e.printStackTrace();
        }
    }
    
    public String selectQuery(){
        String temp = "";
        try{
        String sql = "SELECT * FROM  tickets;";
        ResultSet rs = stmt.executeQuery(sql);

        // 4. Loop through the Results
        while (rs.next()) {
            //Retrieving data by column name
            temp += "Name: " + rs.getString("passenger_Name") + "\n";
            temp += "Dept: " + rs.getString("destination")+ "\n";
            temp += "Ticket Class: " + rs.getString("ticketClass")+ "\n";
            temp += "Price: " + rs.getInt("price") + "\n---\n";
            
        }
        } catch(SQLException e){
            System.out.println("Something went wrong");
        }
        return temp;
    } 

    public void insertTicket(String name, String destination, String ticketClass, Double price ) {
   
        String sql = "INSERT INTO tickets (passenger_Name,destination, ticketClass,price) VALUES ('"+name+"','"+destination+"','"+ticketClass+"','"+price+"');";

    try {
        stmt.executeUpdate(sql);
        System.out.println("Successfully Inserted");
        
    } catch (SQLException e) {
        System.out.println("Something went wrong with inserting");
        e.printStackTrace();
    }
   
}
    
   /* public ArrayList<TrainTicket> searchTickets(ArrayList<TrainTicket> masterList, String searchTerm) {
    ArrayList<TrainTicket> results = new ArrayList<>();
    
    String sql = "SELECT * FROM tickets WHERE destination LIKE ?;";
    ResultSet rs = stmt.executeQuery(sql);
    
    for (TrainTicket t : masterList) {
        // use contains() for partial matches, or equalsIgnoreCase() for exact matches
        if (t.getDestination().toLowerCase().contains(searchTerm.toLowerCase())) {
            results.add(t);
        }
    }
    
    return results;
}*/
    public ArrayList<TrainTicket> searchTickets(String searchTerm) {
    ArrayList<TrainTicket> results = new ArrayList<>();
    // Use a PreparedStatement to prevent SQL injection and handle quotes automatically
    String sql = "SELECT * FROM tickets WHERE destination LIKE ?;";

    try {
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, "%" + searchTerm + "%"); // The % signs allow partial matches (e.g., "Cape" finds "Cape Town")
        
        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            // Create a ticket object from the database row
            TrainTicket t = new TrainTicket(
                rs.getString("passenger_Name"),
                rs.getString("destination"),
                rs.getString("ticketClass"),
                rs.getDouble("price")
            );
            results.add(t);
        }
    } catch (SQLException e) {
        System.out.println("Search failed");
        e.printStackTrace();
    }
    return results;
}
}