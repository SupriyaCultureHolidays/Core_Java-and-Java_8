/*
 * Module 2, Q2 — Food Delivery App, এবার Spring Container দিয়ে
 * (spring-boot.html sec-22 থেকে sec-34 — Lecture 05-এর পুরো journey, নতুন domain-এ নিজে
 * টাইপ করে practice করার জন্য। কোর্সের OrderService/PaymentService হুবহু কপি কোরো না।)
 *
 * Classes: DeliveryPartner, BikeDelivery, CycleDelivery, DroneDelivery,
 *          FoodOrderService, Restaurant, SmsGateway, AppConfig, Main
 *
 * ── আগে করো (কোনো কোড নয়) ──
 *  1. IntelliJ-তে New Project -> Maven (Spring Boot না!), groupId: in.practice,
 *     artifactId: FoodDeliverySpring
 *  2. pom.xml-এ শুধু একটাই dependency বসাও — org.springframework:spring-context
 *     (mvnrepository.com থেকে version নাও; কোর্সের কোড 7.0.7 ব্যবহার করেছে) — sec-22
 *  3. সব ক্লাস in.practice.food package-এ রাখো
 *
 * ── কী প্র্যাকটিস হচ্ছে ──
 *  1. @Component, @Configuration, @ComponentScan     — Spring নিজে অবজেক্ট বানাবে (sec-24)
 *  2. ApplicationContext + getBean()                 — Container থেকে Bean চাওয়া (sec-24)
 *  3. Constructor Injection (@Autowired)             — FoodOrderService (sec-26, sec-27)
 *  4. "expected single matching bean but found 3"    — ইচ্ছা করে এররটা দেখা (sec-29)
 *  5. @Primary ও @Qualifier                          — কনফিউশন দূর করা (sec-30)
 *  6. @Component কোথায় চলে না                        — Restaurant(String, double) ও
 *                                                      SmsGateway (third-party) (sec-31)
 *  7. @Bean দিয়ে Bean বানানো ও wiring                — AppConfig (sec-32, sec-33)
 *
 * ── Build Order ──
 *  1. DeliveryPartner (interface)
 *  2. BikeDelivery, CycleDelivery, DroneDelivery — @Component, DeliveryPartner implement করে
 *  3. Restaurant, SmsGateway — @Component ছাড়া (কেন, সেটা ফাইলের ভেতরে লেখা আছে)
 *  4. FoodOrderService — DeliveryPartner + SmsGateway নেয় (constructor injection)
 *  5. AppConfig — @Configuration + @ComponentScan + @Bean মেথডগুলো
 *  6. Main — নিচের ধাপগুলো একটা একটা করে
 *
 * ── Main-এ যা করতে হবে (ধাপে ধাপে, প্রতিটা ধাপের পর রান করো) ──
 *  ধাপ ১: শুধু BikeDelivery-তে @Component রাখো, বাকি দুটোতে না। Container বানাও,
 *         getBean(FoodOrderService.class) নিয়ে placeOrder("Biryani") কল করো।
 *  ধাপ ২: CycleDelivery আর DroneDelivery-তেও @Component বসাও। রান করো —
 *         কোন এরর আসে? এররের পুরো লাইনটা নিচের নোটে কপি করো (sec-29)।
 *  ধাপ ৩: DroneDelivery-তে @Primary বসাও। রান করো — কে deliver করছে?
 *  ধাপ ৪: @Primary রেখেই FoodOrderService-এর constructor parameter-এ
 *         @Qualifier("cycleDelivery") দাও। এবার কে জিতলো — @Primary না @Qualifier? (sec-30)
 *  ধাপ ৫: getBean("restaurant", Restaurant.class) দিয়ে Restaurant নিয়ে তার নাম ও rating
 *         প্রিন্ট করো। Bean-এর নাম "restaurant" কোথা থেকে এলো? (sec-32)
 *  ধাপ ৬: একই Restaurant Bean দুবার getBean() করে == দিয়ে তুলনা করো, true না false?
 *  ধাপ ৭ (এরর দেখা): AppConfig-এর @ComponentScan-এ ভুল package দাও
 *         (যেমন "in.practice.wrong") — কোন এরর আসে? তারপর ঠিক করে দাও (sec-25)।
 *
 * Output (নমুনা, ধাপ ৪-এর পর):
 * Order placed: Biryani
 * Cycle partner is delivering your order 🚲
 * SMS sent [FOODAPP]: Your Biryani is on the way!
 */
package in.practice.food;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        // TODO ধাপ ১: AnnotationConfigApplicationContext(AppConfig.class) দিয়ে context বানাও
        //   — খেয়াল করো: এখানে কোথাও "new FoodOrderService(...)" লিখবে না, সেটাই IoC

        // TODO: context.getBean(FoodOrderService.class) নিয়ে placeOrder("Biryani") কল করো

        // TODO ধাপ ৫-৬: Restaurant Bean নাও, নাম/rating প্রিন্ট করো, দুবার নিয়ে == তুলনা করো
    }
}

// ── এখানে নিজের observation নোট লেখো ──
// ধাপ ২-এর এরর      -> ?
// ধাপ ৩-এ কে deliver -> ?
// ধাপ ৪: @Primary vs @Qualifier, কে জিতলো, কেন -> ?
// ধাপ ৫: Bean-এর নাম কোথা থেকে -> ?
// ধাপ ৬: == এর ফল ও কারণ -> ?
// ধাপ ৭-এর এরর      -> ?
