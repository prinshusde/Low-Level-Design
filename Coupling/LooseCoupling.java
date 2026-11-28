
interface NotificationService{
    void sendNotification(String message);
}


class EmailService implements NotificationService{
   public void sendNotification(String message){
        System.out.println("Email sent with message: " + message);
    }
}


class EmailSMS implements NotificationService{
    public void sendNotification(String message){
          System.out.println("SMS sent with message: " + message);
    }
    }



class OrderClass{
    NotificationService ns;

    public OrderClass(NotificationService ns){
        this.ns = ns;
    }
   
        // order logic

        public void placeOrder(String message){ 
            System.out.println("Order placed with message: " + message);
             // send notification
        ns.sendNotification(message);
        }

       
        
}

public class LooseCoupling{
    public static void main(String args[]){
        NotificationService emailService = new EmailService();
        NotificationService smsService = new EmailSMS();

        OrderClass order1 = new OrderClass(emailService);
        OrderClass order2 = new OrderClass(smsService);

        order1.placeOrder("Order for product XYZ");
        order2.placeOrder("Order for product ABC");
    }
}