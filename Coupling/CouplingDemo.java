
class EmailService{
   public void sendEmail(String message){
        System.out.println("Email sent with message: " + message);
    }
}


class EmailSMS{
    public void sendSMS(String message){
          System.out.println("SMS sent with message: " + message);
    }
    }



class OrderClass{
    EmailService emailService = new EmailService();
   
        // order logic

        public void placeOrder(String message){ 
            System.out.println("Order placed with message: " + message);
             // send notification
        emailService.sendEmail(message);
        }

       
        
}

public class CouplingDemo{
    public static void main(String args[]){
        OrderClass order = new OrderClass();
        order.placeOrder("Order for product XYZ");
        System.out.println("Hello");
    }
}