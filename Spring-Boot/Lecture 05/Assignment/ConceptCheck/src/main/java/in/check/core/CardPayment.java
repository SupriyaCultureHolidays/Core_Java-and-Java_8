package in.check.core;

import org.springframework.stereotype.Component;

// TODO ২: Spring Bean বানাও
@Component
public class CardPayment implements PaymentService {
    @Override
    public void pay(int amount) {
        System.out.println("Paid Rs." + amount + " via Card");
    }
}
