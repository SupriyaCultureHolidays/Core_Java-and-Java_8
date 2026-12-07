package in.check.core;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

// TODO ২: Spring Bean বানাও। দুটো PaymentService-এর মধ্যে এটাকেই ডিফল্ট (প্রথম পছন্দ) বানাও।
@Component
@Primary
public class UpiPayment implements PaymentService {
    @Override
    public void pay(int amount) {
        System.out.println("Paid Rs." + amount + " via UPI");
    }
}
