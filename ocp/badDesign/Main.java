

public class Main{
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment("CREDIT_CARD", 100.0);
        paymentProcessor.processPayment("UPI", 200.0);
        paymentProcessor.processPayment("WALLET", 300.0);
    }
}