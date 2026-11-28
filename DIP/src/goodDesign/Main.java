package goodDesign;

public class Main {
    static void main(String[] args) {
        Order order = new Order("123","test@gmail.com","9876543201");

        EmailConfirmationSender email = new EmailConfirmationSender();
        SmsConfirmationSender sms  = new SmsConfirmationSender();

        OrderService orderService = new OrderService(sms);

        orderService.placeOrder(order);
    }
}
