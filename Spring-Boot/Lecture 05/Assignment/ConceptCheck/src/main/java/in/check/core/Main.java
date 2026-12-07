/*
 * Lecture 05 — Concept Check: IoC Container, @Component, @Primary/@Qualifier, @Bean
 * নোট: spring-boot.html sec-22 থেকে sec-34  ·  সময়: ~২৫ মিনিট
 *
 * রেডি: pom.xml (spring-context), PaymentService (interface), ReceiptPrinter (সাধারণ ক্লাস),
 *       pay()/print()-এর ভেতরের লেখা, দরকারি imports।
 *
 * ── লেখো ──
 *  TODO ১. AppConfig — দুটো annotation
 *  TODO ২. UpiPayment, CardPayment — Bean বানাও, UPI-কে প্রথম পছন্দ
 *  TODO ৩. OrderService — Bean, constructor injection, placeOrder-এ পে করা
 *  TODO ৪. নিচে main()-এ — container (ApplicationContext) চালু করো
 *  TODO ৫. AppConfig — ReceiptPrinter-এর Bean
 *  TODO ৬. নিচে main()-এ — container থেকে OrderService নিয়ে placeOrder("Book", 450)
 *          তারপর ReceiptPrinter নিয়ে print("Book")। (new লিখবে না!)
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. রান করো। "OrderService created" কি "--- context ready ---"-এর আগে আসে, না পরে?
 *         টাকা UPI-তে যায় না Card-এ?
 *  ধাপ ২. UpiPayment থেকে "প্রথম পছন্দ"-এর annotation মুছে রান করো। কী হয়?
 *  ধাপ ৩. (সেটা মুছে রেখেই) OrderService-এর constructor parameter-এ @Qualifier("cardPayment") দাও।
 *         এবার? "cardPayment" নামটা কোথা থেকে এলো — আমরা তো কোথাও লিখিনি?
 *  ধাপ ৪. (সব ফিরিয়ে দিয়ে) UpiPayment আর CardPayment দুটো থেকেই Bean বানানোর annotation মুছে দাও। কী হয়?
 *  ধাপ ৫. ReceiptPrinter-এ @Component নেই, তবু container থেকে পাওয়া যাচ্ছে কেন?
 *         TODO ৫-এর annotation মুছলে কী হবে?
 */
package in.check.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        // TODO ৪: container চালু করো — ডান দিকে কোন ক্লাস, আর ভেতরে কী পাঠাচ্ছ? কেন?
        ApplicationContext context = new AnnotationConfigApplicationContext("in.check.core");
        

        System.out.println("--- context ready ---");

        // TODO ৬
        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder("iphone", 70000);

        ReceiptPrinter receiptPrinter = context.getBean(ReceiptPrinter.class);
        receiptPrinter.print("Book");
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
 * আটকে গেলে hint:
 *   TODO ১ → @Configuration, @ComponentScan          TODO ২ → @Component (+ UPI-তে @Primary)
 *   TODO ৪ → ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
 *            AppConfig.class = configuration-এর metadata — container এটা পড়ে জানে কোথায় Bean খুঁজবে।
 *   TODO ৫ → method-এর উপরে @Bean                     TODO ৬ → context.getBean(OrderService.class)
 *
 * ধাপ ১:  OrderService created
 *         --- context ready ---
 *         Paid Rs.450 via UPI
 *         Order placed: Book
 *         Receipt printed for Book
 *         Bean-গুলো context তৈরির সময়েই বানানো হয় (singleton + eager — Lecture 06-এ বিস্তারিত),
 *         getBean() শুধু তৈরি থাকা অবজেক্টটা দেয়। দুটো PaymentService থাকলেও @Primary থাকায় UPI।
 *
 * ধাপ ২:  context তৈরির সময়েই exception: "No qualifying bean of type 'in.check.core.PaymentService'
 *         available: expected single matching bean but found 2: cardPayment,upiPayment"।
 *         container বুঝতে পারছে না OrderService-কে কোনটা দেবে।
 *
 * ধাপ ৩:  Paid Rs.450 via Card। @Component-এর ডিফল্ট Bean name = ক্লাসের নাম, প্রথম অক্ষর ছোট
 *         (CardPayment → cardPayment)। @Qualifier সেই নাম দিয়েই নির্দিষ্ট Bean বেছে নেয়।
 *
 * ধাপ ৪:  আবার startup-এই exception — এবার "... expected at least 1 bean which qualifies as autowire
 *         candidate"। @Component ছাড়া Spring ক্লাসটা চেনেই না।
 *
 * ধাপ ৫:  @Bean method যে অবজেক্ট রিটার্ন করে, Spring সেটাকেই Bean হিসেবে রাখে (নাম = method-এর নাম)।
 *         যে ক্লাসে @Component বসানো যায় না (third-party) তার জন্যই @Bean। @Bean মুছলে
 *         getBean(ReceiptPrinter.class)-এ NoSuchBeanDefinitionException।
 */
