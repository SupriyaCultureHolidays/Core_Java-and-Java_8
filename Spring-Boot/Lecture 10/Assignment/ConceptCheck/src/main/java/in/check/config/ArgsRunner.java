package in.check.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// TODO ৭: Bean বানাও + args ApplicationArguments হিসেবে পায় এমন runner interface implement করো
@Order(2)
public class ArgsRunner {

    // TODO ৭: এটা interface-এর method — উপরে কোন annotation?
    public void run(ApplicationArguments args) {
        System.out.println("option payment.provider : " + args.getOptionValues("payment.provider"));
        System.out.println("non-option args         : " + args.getNonOptionArgs());
    }
}
