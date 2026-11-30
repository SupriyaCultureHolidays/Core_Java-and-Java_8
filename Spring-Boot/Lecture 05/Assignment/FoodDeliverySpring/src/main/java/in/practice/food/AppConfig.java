// Spring-কে কনফিগার করার ক্লাস (sec-24, sec-32, sec-34)।
// এখানে দুটো কাজ একসাথে: @ComponentScan দিয়ে @Component ক্লাস খোঁজা, আর @Bean দিয়ে
// সেই ক্লাসগুলোর Bean বানানো যেগুলোতে @Component দেওয়া যায় না।
package in.practice.food;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.ComponentScan;
// import org.springframework.context.annotation.Configuration;

// @Configuration বসাও
// @ComponentScan("in.practice.food") বসাও
//   — ভেবে দেখো: package নাম না দিলে কোন package স্ক্যান হতো? (sec-25)
public class AppConfig {

    // @Bean
    // public Restaurant restaurant()
    // — new Restaurant("Arsalan", 4.5) রিটার্ন করো (নাম/rating তোমার ইচ্ছামতো)
    // — Bean-এর নাম হবে মেথডের নাম, মানে "restaurant"

    // @Bean
    // public SmsGateway smsGateway()
    // — new SmsGateway("FOODAPP") রিটার্ন করো

    // Bonus (sec-33): দ্বিতীয় একটা @Bean মেথড বানাও — premiumRestaurant(), যেটা আরেকটা
    // Restaurant রিটার্ন করে। এবার Main-এ getBean(Restaurant.class) (নাম ছাড়া) করলে কী এরর
    // আসে? একটা @Bean মেথডে @Primary বসিয়ে ঠিক করো।
}
