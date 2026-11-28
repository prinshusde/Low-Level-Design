package goodDesign;

public class SmsConfirmationSender implements OrderConfirmationSender{
    public void sendConfirmation(Order order){
        System.out.println("Sending SMS to: "
                + order.getCustomerPhone());
    }

}
