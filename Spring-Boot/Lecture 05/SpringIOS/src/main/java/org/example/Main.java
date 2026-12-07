package org.example;

import org.example.Payment.CardPayment;
import org.example.Payment.Payment;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        Payment payment = context.getBean(CardPayment.class);
//        payment.pay();

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();
    }
}
