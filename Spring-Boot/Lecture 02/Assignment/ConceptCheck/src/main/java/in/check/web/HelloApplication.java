package in.check.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Spring Initializr যেমন বানায় — এখানে হাত দেওয়ার দরকার নেই।
// main() চালালে embedded Tomcat চালু হয়, আর এই package-এর সব @RestController খুঁজে নেয়।
@SpringBootApplication
public class HelloApplication {

    public static void main(String[] args) {
        SpringApplication.run(HelloApplication.class, args);
    }
}
