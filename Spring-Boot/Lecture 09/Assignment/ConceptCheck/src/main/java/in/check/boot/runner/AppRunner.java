package in.check.boot.runner;

import in.check.boot.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// TODO ৫: Bean বানাও + startup-এর পরে নিজে থেকে চলে এমন interface implement করো
@Component
public class AppRunner implements  CommandLineRunner{

    // TODO ৫: OrderService field + constructor injection
    private  OrderService orderService;
    AppRunner(OrderService orderService){
        this.orderService = orderService;
    }

    // TODO ৫: interface-এর method লেখো। ভেতরে প্রথমে এই লাইন, তারপর placeOrder():
    //     System.out.println("AppRunner.run() started");
    @Override
    public  void run (String... args){
        System.out.println("AppRunner.run() started");
        orderService.placeOrder();

    }
}
