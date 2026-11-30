// Part C — একটা eager singleton, যার lazy InvoiceGenerator লাগে (sec-45)।
// C1-এ এই ক্লাসে @Component দিও না; C2-তে দাও; C3-তে parameter-এ @Lazy যোগ করো।
package in.practice.hotel;

// import org.springframework.context.annotation.Lazy;
// import org.springframework.stereotype.Component;

// C2 থেকে @Component বসাও
public class CheckoutService {

    // private final InvoiceGenerator invoiceGenerator;

    // C2: constructor — CheckoutService(InvoiceGenerator invoiceGenerator)
    // C3: constructor — CheckoutService(@Lazy InvoiceGenerator invoiceGenerator)
    // — দুই ক্ষেত্রেই "CheckoutService created" print করো

    // checkout(String room)
    // — "Checking out <room>" print করো
    // — তারপর invoiceGenerator.generate(room) কল করো

    // ── C2 আর C3-এর পার্থক্য নিজের ভাষায় লেখো ──
    // @Lazy ক্লাসের উপর             -> ?
    // @Lazy constructor parameter-এ  -> ?
}
