import java.math.BigDecimal;

public class PaymentProcessor{


    public void processPayment(PaymentMethod paymentMethod, double amount) {
        paymentMethod.pay(new BigDecimal(String.valueOf(amount)));
    }
}
          
    
