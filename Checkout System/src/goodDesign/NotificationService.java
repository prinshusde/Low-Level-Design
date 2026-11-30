package goodDesign;

public class NotificationService {
    public void sendOrderConfirmation(Order order){
        System.out.println("Sending confirmation email to: " +order.getMail());
    }
}
