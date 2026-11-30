package org.example;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService  paymentService;
//    @AutoWired()
//    public OrderService(PaymentService  paymentService){
//        this.paymentService = paymentService;
//    }
//
    @AutoWired()
    public void setPaymentService(PaymentService paymentService){
        this.paymentService = paymentService;
    }
    void payOrder(){
        paymentService.pay();
        System.out.println("Order Service ");
    }
}
