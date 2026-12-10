package in.check.config;

import java.util.Arrays;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// TODO ৬: Bean বানাও + args সাধারণ String হিসেবে পায় এমন runner interface implement করো
@Order(1)
public class StartupRunner {

    private final StoreInfo store;
    private final PaymentProperties payment;

    public StartupRunner(StoreInfo store, PaymentProperties payment) {
        this.store = store;
        this.payment = payment;
    }

    // TODO ৬: এটা interface-এর method — উপরে কোন annotation?
    public void run(String... args) {
        System.out.println("Store    : " + store.getName() + ", " + store.getCity());
        System.out.println("Payment  : " + payment.getProvider()
                + " | retry=" + payment.getRetryCount()
                + " | enabled=" + payment.isEnabled()
                + " | timeout=" + payment.getTimeout());
        System.out.println("raw args : " + Arrays.toString(args));
    }
}
