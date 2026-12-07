package org.example.Payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("UP")
public class UpiPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Upi Payment");
    }
}
