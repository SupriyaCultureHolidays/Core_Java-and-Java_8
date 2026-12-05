package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        PaymentService payment = context.getBean(PaymentService.class);
        payment.pay();

        OrderService order = context.getBean(OrderService.class);
        order.payOrder();
    }
}
