package in.check.di;

// Loose coupling — Notifier বাইরে থেকে আসবে, এই ক্লাস জানবেই না সেটা Email না SMS।
public class OrderService {

    // TODO ২: Notifier টাইপের একটা private final field
    private final Notifier noti;

    // TODO ৩: constructor — Notifier নেবে আর field-এ রাখবে (constructor injection)
    OrderService(Notifier noti) {
        this.noti = noti;
    }

    public void placeOrder(String item) {
        System.out.println("Order placed: " + item);
        // TODO ৪: notifier দিয়ে "Your <item> is on the way" পাঠাও
        noti.send("Your " + item + " is on the way");
    }
}
