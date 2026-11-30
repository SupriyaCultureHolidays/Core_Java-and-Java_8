package org.example;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class OrderService {
    @Autowired()
    private PaymentService  paymentService;
//    @AutoWired()
//    public OrderService(PaymentService  paymentService){
//        this.paymentService = paymentService;
//    }
//
// @Autowired()
//    public void setPaymentService(PaymentService paymentService){
//        this.paymentService = paymentService;
//    }
    void payOrder(){
        paymentService.pay();
        System.out.println("Order Service ");
    }
}
