/*
 * Lecture 09 — Concept Check: Spring Boot startup, @SpringBootApplication, Auto-configuration
 * নোট: Spring-Boot/Lecture 09/notes/Notes.pdf  ·  সময়: ~২০ মিনিট
 *
 * রেডি: pom.xml (Boot parent + spring-boot-starter), application.properties, AppConfig,
 *       package structure (service/, runner/), print-এর লেখা।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main configuration annotation (একটা annotation-এ তিনটে কাজ)
 *  TODO ২. main()-এ — Boot অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো।
 *          (Spring Core-এ লিখতাম new AnnotationConfigApplicationContext(...) — Boot-এ কোন লাইন?)
 *          তারপর main()-এর শেষ লাইনটা uncomment করো।
 *  TODO ৩. service/PaymentService — Bean
 *  TODO ৪. service/OrderService — Bean, PaymentService-কে CONSTRUCTOR injection দিয়ে নাও,
 *          placeOrder()-এ pay() ডাকো
 *  TODO ৫. runner/AppRunner — Bean, আর এমন interface implement করো যার method
 *          container ready হওয়ার পরে নিজে থেকেই চলে। ভেতরে placeOrder() ডাকো।
 *          (main()-এ getBean() করবে না — সেটাই এই লেকচারের মূল কথা)
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. রান করো। print-গুলো কোন ক্রমে আসবে — "main(): run() returned" runner-এর আগে না পরে?
 *         "Tomcat started" লাইন আসবে? প্রোগ্রাম কি নিজে থেকে শেষ হয়ে যাবে?
 *  ধাপ ২. TODO ১-এর annotation-কে বানাও  (scanBasePackages = "in.check.boot.runner")
 *         অ্যাপ start হবে? না হলে error-এ কোন ক্লাসের নাম আসবে?
 *  ধাপ ৩. pom.xml-এ web starter-এর comment তুলে দাও (Maven reload)। কোন নতুন লাইন আসবে?
 *         "main(): run() returned" আসার পরে প্রোগ্রাম শেষ হবে? (শেষ না হলে Stop বোতাম দিয়ে থামাও)
 *  ধাপ ৪. AppConfig-এ "//@Bean"-এর comment তুলে দাও। শেষ লাইনে true না false? কেন?
 */
package in.check.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
@SpringBootApplication
public class BootCheckApplication {

    public static void main(String[] args) {
        System.out.println("main(): calling run()");

        // TODO ২
        ConfigurableApplicationContext context = SpringApplication.run(BootCheckApplication.class, args);


        System.out.println("main(): run() returned");
        // TODO ২-এর পরে uncomment করো:
        System.out.println("Boot default executor present? " + context.containsBean("applicationTaskExecutor"));
    }
}

// ── predict লেখো ──
// ধাপ ১ -> ?
// ধাপ ২ -> ?
// ধাপ ৩ -> ?
// ধাপ ৪ -> ?

/*
 * ═════════════════ উত্তর — নিজে লিখে, রান করার পরে পড়ো ═════════════════
 *
 * আটকে গেলে hint:
 *  TODO ১ → @SpringBootApplication  (= @SpringBootConfiguration + @EnableAutoConfiguration + @ComponentScan)
 *  TODO ২ → ConfigurableApplicationContext context = SpringApplication.run(BootCheckApplication.class, args);
 *  TODO ৩/৪ → @Component; OrderService-এ private final PaymentService field + constructor
 *  TODO ৫ → @Component + implements CommandLineRunner, method: public void run(String... args)
 *
 * ধাপ ১:  main(): calling run()
 *         (Boot-এর INFO log, শেষে "Started BootCheckApplication in ...")
 *         AppRunner.run() started
 *         Payment done
 *         Order placed
 *         main(): run() returned
 *         Boot default executor present? true
 *   - CommandLineRunner চলে run()-এর ভেতরেই, context ready হওয়ার পরে — তাই runner-এর লাইন আগে,
 *     "run() returned" পরে।
 *   - "Tomcat started" আসে না, প্রোগ্রাম নিজে থেকে শেষ হয়। classpath-এ কোনো web class নেই,
 *     তাই Boot এটাকে সাধারণ console অ্যাপ ভাবে। (Spring Boot ≠ শুধু Web API)
 *   - applicationTaskExecutor ক্লাসটা তুমি লেখোনি — Boot-এর auto-configuration নিজে বানিয়েছে।
 *
 * ধাপ ২:  APPLICATION FAILED TO START
 *         Parameter 0 of constructor in in.check.boot.runner.AppRunner required a bean of type
 *         'in.check.boot.service.OrderService' that could not be found.
 *   - scan এখন শুধু runner package-এ, তাই service/-এর ক্লাসগুলো Bean হয়নি। ডিফল্টে Boot scan করে
 *     main ক্লাসের package আর তার সব sub-package — তাই main ক্লাস root package-এ রাখা হয়।
 *
 * ধাপ ৩:  নতুন লাইন: "Tomcat initialized with port 8080" আর "Tomcat started on port 8080".
 *         বাকি print একই, "main(): run() returned"-ও আসে — কিন্তু প্রোগ্রাম চলতেই থাকে।
 *   - একটা dependency যোগ করাতেই classpath-এ web class এল → Boot নিজেই Tomcat চালু করল, আর server
 *     HTTP request-এর জন্য অপেক্ষা করে বলে অ্যাপ বন্ধ হয় না। কোনো Java code বদলাইনি।
 *
 * ধাপ ৪:  শেষ লাইন: Boot default executor present? false
 *   - তোমার নিজের Executor Bean আছে, তাই Boot তার default (applicationTaskExecutor) আর বানায় না।
 *     এটাই @ConditionalOnMissingBean: "developer না বানালে তবেই default বানাও" — তোমার Bean জেতে।
 */
