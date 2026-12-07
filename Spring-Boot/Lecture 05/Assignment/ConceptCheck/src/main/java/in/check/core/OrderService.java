package in.check.core;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

// TODO ৩: Spring Bean বানাও
@Component
public class OrderService {

    // TODO ৩: PaymentService-এর private final field, আর constructor injection
    // (constructor-এর ভেতরে প্রথমে "OrderService created" ছাপো)
    // ভাবো: constructor একটাই হলে @Autowired লাগে কি?
    private final PaymentService paymentService;

    OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder(String item, int amount) {
        // TODO ৩: paymentService দিয়ে amount পে করো
        paymentService.pay(amount);
        System.out.println("Order placed: " + item);
    }
}
