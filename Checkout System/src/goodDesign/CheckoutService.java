package goodDesign;



import java.util.HashMap;
import java.util.Map;

class CheckoutService {


private final PriceCalculator priceCalculator;
private final DiscountCalculator discountCalculator;
private final PaymentService paymentService;
private  final OrderRepository orderRepository;
private final NotificationService notificationService;


public CheckoutService(PriceCalculator priceCalculator,
                       DiscountCalculator discountCalculator,
                       PaymentService paymentService,
                       OrderRepository orderRepository,
                       NotificationService notificationService
                       ){

        this.priceCalculator=priceCalculator;
        this.discountCalculator=discountCalculator;
        this.paymentService=paymentService;
        this.orderRepository=orderRepository;
        this.notificationService=notificationService;
}


public Order placeOrder(CheckoutRequest request){
    if (request == null ||
            request.getItems() == null ||
            request.getItems().isEmpty()) {
        throw new IllegalArgumentException("Cart is empty");
    }

    // 1. Calculate subtotal

    double subtotal = priceCalculator.calSubTotal(
            request.getItems()
    );

    // 2. Calculate discount

    double discount = discountCalculator.discountCalculator(request.getCouponCode(), subtotal);

    double total = Math.max(0, subtotal - discount);

    // 3. Process payment

    paymentService.processPayment(request.getPaymentMethod(),request.getPaymentDetails(),total);
    // 4. Save the order
    Order order = orderRepository.save(total,request.getEmail());
    // 5. Send confirmation

    notificationService.sendOrderConfirmation(order);

    return order;
}





}