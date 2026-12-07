package org.example;

import org.springframework.stereotype.Component;
import org.example.Payment.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

//Spring automatically creates a bean from the class
@Component
public class OrderService {
    // @Autowired is used to inject a dependency automatically. This is called
    // Dependency Injection (DI).
    // field injection
    // @Autowired
    private Payment payment;

    // Constractor injection
//    @Autowired
//    public OrderService(Payment payment){
//    this.payment = payment;
//    }
    // setter injection
    @Autowired 
     public void setPaymentService(@Qualifier("UP") Payment payment){
         this.payment =payment;
     }

    public void placeOrder() {
        payment.pay();
        System.out.println("Order placed");
    }

}
