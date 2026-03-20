


/**
 *
 * @author BrandonSneyd
 */
public class TrainTicket {
    
  //1.1  
  private String passengerName;
  private String destination;
  private String ticketClass;  
  private double basePrice = 0.00;  
    
  public TrainTicket(String n, String d, String tc, double bp){
       passengerName = n;
       destination = d;
       ticketClass = tc;
       basePrice = bp;
  }  
  
  public String getPassengerName(){
      return passengerName;
  }
  
  public String getDestination(){
      return destination;
  }
  
  public String getTicketClass(){
      return ticketClass;
  }
  
  public double getBasePrice(){
      return basePrice;
  }
  
  public void displayTicket(){
      System.out.println("===== Train Ticket Details =====" + "\nPassenger Name: " + passengerName
      + "\nDestination: " + destination + "\nClass: " + ticketClass + "\nTotal Price: R" + basePrice );
  }
  
}
