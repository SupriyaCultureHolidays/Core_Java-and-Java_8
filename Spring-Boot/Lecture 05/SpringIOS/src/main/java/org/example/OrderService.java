package org.example;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

//Spring automatically creates a bean from the class
@Component
public class OrderService {
    // @Autowired is used to inject a dependency automatically. This is called
    // Dependency Injection (DI).
    // field injection
    @Autowired
    private PaymentService paymentService;

    // Constractor injection
    // @Autowired
    // public OrderService(PaymentService paymentService){
    // this.paymentService = paymentService;
    // }
    // setter injection
`
    //
    // red()
    // public void setPaymentService(PaymentService paymentService){
    // this.payment
    //
    void payOrd paymentService.pay();stem.out.println("Order Service ");

}
