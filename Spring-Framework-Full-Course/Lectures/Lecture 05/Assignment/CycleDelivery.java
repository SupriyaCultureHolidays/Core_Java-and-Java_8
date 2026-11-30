// DeliveryPartner-এর দ্বিতীয় implementation।
// ধাপ ১-এ @Component দিও না। ধাপ ২-এ দিয়ে দেখো একই টাইপের একাধিক Bean হলে
// Spring কেন কনফিউজড হয় (sec-29)।
package in.practice.food;

// import org.springframework.stereotype.Component;

// ধাপ ২-এ @Component বসাও
// — ডিফল্ট Bean নাম হবে "cycleDelivery" (ক্লাসের নামের প্রথম অক্ষর ছোট) — ধাপ ৪-এর
//   @Qualifier-এ ঠিক এই নামটাই লাগবে
public class CycleDelivery /* implements DeliveryPartner */ {

    // deliver(String item) override করো
    // — "Cycle partner is delivering your order 🚲" print করবে
}
