// Common configuration — Part A–C-এর জন্য @ComponentScan, Part D-এর জন্য দুটো @Bean।
package in.practice.hotel;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.ComponentScan;
// import org.springframework.context.annotation.Configuration;

// @Configuration বসাও
// @ComponentScan("in.practice.hotel") বসাও
public class AppConfig {

    // ── Part D (sec-42) ──
    // @Bean public Room deluxeRoom()  — new Room("Deluxe") রিটার্ন করো
    // @Bean public Room suiteRoom()   — new Room("Suite") রিটার্ন করো
    //
    // একই ক্লাস Room, কিন্তু দুটো আলাদা @Bean মেথড = দুটো আলাদা BeanDefinition।
    // Spring-এর singleton মানে "এক BeanDefinition-এ এক অবজেক্ট", "এক ক্লাসে এক অবজেক্ট" না।

    // ── Bonus (sec-46): Global Lazy, plain Spring Core-এ ──
    // Spring Boot-এ spring.main.lazy-initialization=true লাগে, কিন্তু এখানে
    // application.properties নেই। Spring Core-এ একই কাজ:
    //   @ComponentScan(value = "in.practice.hotel", lazyInit = true)
    // এটা দিয়ে দেখো startup-এ কোনো @Component Bean আর তৈরি হয় কিনা। তারপর FrontDesk-এ
    // @Lazy(false) দিয়ে শুধু সেটাকে eager বানাও। কাজ শেষে lazyInit সরিয়ে দাও।
}
