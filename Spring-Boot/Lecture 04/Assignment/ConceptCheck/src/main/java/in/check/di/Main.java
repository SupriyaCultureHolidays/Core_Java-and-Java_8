/*
 * Lecture 04 — Concept Check: Dependency Injection ও IoC (Spring ছাড়া)
 * নোট: spring-boot.html sec-16 থেকে sec-21  ·  সময়: ~২০ মিনিট
 *
 * রেডি: Notifier (interface), EmailNotifier, TightOrderService (তুলনার জন্য — খারাপ উদাহরণ)।
 *
 * ── লেখো ──
 *  TODO ১. SmsNotifier.java — Notifier implement করো
 *  TODO ২–৪. OrderService.java — field, constructor injection, placeOrder-এ notify
 *  TODO ৫. নিচে main()-এ — একটা EmailNotifier বানাও, সেটা OrderService-এর constructor-এ দাও,
 *          placeOrder("Laptop") কল করো। নিজের dependency নিজে জোড়া লাগাচ্ছ — এটাই "manual DI"।
 *
 * ── তারপর: আগে predict → রান → মেলাও ──
 *  ধাপ ১. রান করো। output কী?
 *  ধাপ ২. main()-এ শুধু EmailNotifier → SmsNotifier করো। OrderService.java-তে কি একটা লাইনও বদলাতে হলো?
 *  ধাপ ৩. TightOrderService খোলো। এটাকে SMS পাঠাতে বলতে হলে কোন ফাইল বদলাতে হবে? কেন সেটা খারাপ?
 *  ধাপ ৪. main()-এ OrderService-কে notifier-এর বদলে null দিয়ে চালাও। কোথায়, কোন exception? দোষটা কার?
 *  ধাপ ৫. (শুধু ভাবো) এখানে "Inversion of Control" কোথায়? OrderService-এর dependency কে বানাচ্ছে?
 */
package in.check.di;

public class Main {

    public static void main(String[] args) {
        // TODO ৫
        Notifier notifer = new EmailNotifier();
        OrderService order =  new OrderService(notifer);
        order.placeOrder("Laptop");

        System.out.println("---");
         new TightOrderService().placeOrder("Phone");
    }
}

// ── predict লেখো ──
// ধাপ ১ -> ?
// ধাপ ২ -> ?
// ধাপ ৩ -> ?
// ধাপ ৪ -> ?
// ধাপ ৫ -> ?

/* ═════════════════ উত্তর — নিজে লিখে, রান করার পরে পড়ো ═════════════════
 *
 * আটকে গেলে hint: TODO ৫-এ টাইপ লিখো interface-এর নামে — Notifier notifier = new EmailNotifier();
 *                  তাহলে ধাপ ২-এ শুধু ডান দিকটা বদলালেই হবে।
 *
 * ধাপ ১:  Order placed: Laptop
 *         EMAIL: Your Laptop is on the way
 *         ---
 *         Order placed: Phone
 *         EMAIL: Your Phone is on the way
 *
 * ধাপ ২:  প্রথম অংশে "SMS: ..." আসে। OrderService-এ একটা লাইনও বদলায়নি — কারণ সে শুধু Notifier
 *         interface চেনে। কোন implementation যাবে সেটা ঠিক করছে বাইরের কেউ (main)। এটাই loose coupling।
 *         (TightOrderService তখনও EMAIL-ই পাঠায়।)
 *
 * ধাপ ৩:  TightOrderService.java নিজেই বদলাতে হবে (EmailNotifier → SmsNotifier)। খারাপ কারণ: একটা ক্লাসের
 *         ভেতরের কোড বদলাতে হচ্ছে শুধু তার dependency বদলানোর জন্য; টেস্টে fake notifier দেওয়ারও উপায় নেই।
 *
 * ধাপ ৪:  "Order placed: Laptop" ছাপা হয়, তারপর notify করার লাইনে NullPointerException।
 *         OrderService ধরে নিয়েছে কেউ তাকে ঠিক dependency দেবে — দেওয়ার দায়িত্ব বাইরের (main-এর)।
 *         Spring-এ এই "বাইরের কেউ"-টাই হবে IoC container।
 *
 * ধাপ ৫:  OrderService নিজে new করছে না — অবজেক্ট বানানো আর জোড়া লাগানোর নিয়ন্ত্রণ চলে গেছে main-এর
 *         হাতে। নিয়ন্ত্রণ উল্টে গেল = Inversion of Control। পরের লেকচারে এই কাজটা main-এর বদলে Spring করবে।
 */
