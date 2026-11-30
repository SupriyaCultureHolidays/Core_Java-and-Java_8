// মূল service। এখানে Constructor Injection প্র্যাকটিস হবে (sec-26, sec-27)।
// কোনো dependency নিজে "new" করবে না — Spring container constructor-এর মাধ্যমে দেবে।
package in.practice.food;

// import org.springframework.beans.factory.annotation.Qualifier;
// import org.springframework.stereotype.Component;

// @Component বসাও
public class FoodOrderService {

    // দুটো final field রাখো:
    //  — DeliveryPartner deliveryPartner
    //  — SmsGateway smsGateway
    // (final কেন? মনে করো sec-27: constructor injection-এ field final করা যায়, মানে
    //  একবার সেট হলে আর বদলাবে না — immutability)

    // constructor — FoodOrderService(DeliveryPartner deliveryPartner, SmsGateway smsGateway)
    // — ক্লাসে একটাই constructor থাকলে @Autowired না লিখলেও চলে (sec-26) — চাইলে লিখে
    //   আবার মুছে দেখো, দুই ক্ষেত্রেই কাজ করে কিনা
    // — ধাপ ৪-এ DeliveryPartner parameter-এর আগে @Qualifier("cycleDelivery") বসাবে

    // placeOrder(String item)
    // — "Order placed: <item>" print করবে
    // — deliveryPartner.deliver(item) কল করবে
    // — smsGateway.send("Your " + item + " is on the way!") কল করবে
}

// ── ভেবে দেখো (উত্তর নিচে কমেন্টে লেখো) ──
// ১. এই ক্লাসে field injection (@Autowired private DeliveryPartner ...) করলে Spring ছাড়া
//    unit test লিখতে গেলে কী সমস্যা হতো? (sec-27)
//    -> ?
