package org.example;

public class EmailNotification implements Notification{
    @Override
    public void alert(){
        System.out.println("Email Notification");
    }
}
