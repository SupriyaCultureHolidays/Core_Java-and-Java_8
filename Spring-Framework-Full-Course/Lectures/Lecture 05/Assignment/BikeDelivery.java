// DeliveryPartner-এর প্রথম implementation।
// ধাপ ১ থেকেই এর উপর @Component থাকবে — তাহলে @ComponentScan এটাকে খুঁজে পেয়ে
// BeanDefinition বানাবে, তারপর অবজেক্ট (sec-24, sec-28-এর ৭টা ধাপ মনে করো)।
package in.practice.food;

// import org.springframework.stereotype.Component;

// @Component বসাও
public class BikeDelivery /* implements DeliveryPartner */ {

    // deliver(String item) override করো
    // — "Bike partner is delivering your order 🏍" print করবে

    // Bonus: একটা no-arg constructor-এ "BikeDelivery bean created" print করাও —
    // দেখবে getBean() কল করার আগেই, container চালু হওয়ার সময়ই এটা প্রিন্ট হয় (কেন?
    // উত্তর Lecture 06-এ: eager initialization)
}
