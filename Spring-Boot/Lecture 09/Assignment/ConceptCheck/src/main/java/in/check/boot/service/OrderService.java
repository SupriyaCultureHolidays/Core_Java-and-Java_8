package in.check.boot.service;

import org.springframework.stereotype.Component;

// TODO ৪: Spring Bean বানাও
@Component
public class OrderService {

    // TODO ৪: PaymentService field + constructor injection
    private  PaymentService paymentService;

    OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        // TODO ৪: payment করো
        paymentService.pay();

        System.out.println("Order placed");
    }
}
