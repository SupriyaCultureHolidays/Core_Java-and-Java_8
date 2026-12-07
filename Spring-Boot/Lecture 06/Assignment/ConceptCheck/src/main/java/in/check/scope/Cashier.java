package in.check.scope;

import org.springframework.stereotype.Component;

// TODO ৪: Spring Bean (singleton) বানাও, আর constructor injection দিয়ে একটা ShoppingCart নাও
@Component
public class Cashier {

    // TODO ৪: field + constructor
    private ShoppingCart shoppingCart;

    Cashier(ShoppingCart shoppingCart){
        this.shoppingCart = shoppingCart;
    }
    

    public void checkout() {
        // TODO ৪: "Cashier checking out cart #<cart-এর id>" ছাপো
        System.out.println("Cashier checking out cart " + shoppingCart.getId());

    }
}
