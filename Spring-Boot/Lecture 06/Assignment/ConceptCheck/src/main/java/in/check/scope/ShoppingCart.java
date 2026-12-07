package in.check.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

// TODO ৩: Spring Bean বানাও, আর এমন scope দাও যাতে container থেকে যতবার চাইবে ততবার নতুন অবজেক্ট আসে
@Component
@Scope("prototype")
public class ShoppingCart {

    private static int counter = 0;
    private final int id = ++counter;          // প্রতিটা নতুন অবজেক্ট আলাদা id পায় — চেনার জন্য

    public ShoppingCart() {
        System.out.println("ShoppingCart #" + id + " created");
    }

    public int getId() {
        return id;
    }
}
