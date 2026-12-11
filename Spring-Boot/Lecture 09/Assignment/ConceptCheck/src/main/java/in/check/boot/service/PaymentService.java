package in.check.boot.service;

import org.springframework.stereotype.Component;

// TODO ৩: Spring Bean বানাও
@Component
public class PaymentService {

    public void pay() {
        System.out.println("Payment done");
    }
}
