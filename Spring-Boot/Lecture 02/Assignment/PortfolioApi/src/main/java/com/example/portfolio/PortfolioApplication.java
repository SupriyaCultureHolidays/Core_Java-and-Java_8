package com.example.portfolio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Spring Initializr যেমন বানায় ঠিক তেমন — এই ক্লাসে হাত দেওয়ার দরকার নেই।
// main() রান করলে embedded Tomcat চালু হবে, আর এই package (com.example.portfolio)
// ও তার sub-package-এর সব @RestController খুঁজে নেবে।
@SpringBootApplication
public class PortfolioApplication {

	public static void main(String[] args) {
		SpringApplication.run(PortfolioApplication.class, args);
	}

}
