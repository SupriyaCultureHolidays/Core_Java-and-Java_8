package in.check.di;

// তুলনার জন্য — Tight coupling: নিজেই নিজের dependency বানায়।
public class TightOrderService {

    private final EmailNotifier notifier = new EmailNotifier();   // ← সমস্যাটা এই লাইনে

    public void placeOrder(String item) {
        System.out.println("Order placed: " + item);
        notifier.send("Your " + item + " is on the way");
    }
}
