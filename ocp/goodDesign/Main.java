

public class Main{
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment(new CreditCardPayment(), 100.0);
        paymentProcessor.processPayment(new UpiPayment(), 200.0);
    }
}