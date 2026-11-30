package goodDesign;

public class EmailConfirmation implements SendConfirmation{
     public void send(Order order){
         System.out.println("Send Email confirmation :"+order.getMail());
     }
}
