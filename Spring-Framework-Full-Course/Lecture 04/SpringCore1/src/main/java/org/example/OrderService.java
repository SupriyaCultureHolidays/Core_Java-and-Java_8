package org.example;

public class OrderService {
    EmailNotification emailNotification;
    OrderService(EmailNotification notification){
        this.emailNotification = notification;
    }
    public  void placeOrder(){
        emailNotification.alert();
        System.out.println("Order Placed");
    }
}
