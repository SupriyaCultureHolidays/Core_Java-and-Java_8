/*
 * Module 2, Q3 — Hotel Booking App: Circular Dependency, Bean Scope ও Lazy/Eager
 * (spring-boot.html sec-35 থেকে sec-47 — Lecture 06-এর তিনটে টপিক, নতুন domain-এ।
 * কোর্সের A/B, OrderService/PaymentService হুবহু কপি কোরো না।)
 *
 * Classes: AppConfig, Main,
 *   Part A — BookingService, RoomService, BookingRegistry
 *   Part B — GuestRequest, FrontDesk
 *   Part C — InvoiceGenerator, CheckoutService
 *   Part D — Room (+ AppConfig-এর দুটো @Bean)
 *
 * ── Project (রেডি আছে) ──
 *  Assignment/HotelBookingSpring — Lecture 05-এর মতোই plain Maven project (Spring Boot
 *  না), শুধু spring-context 7.0.7। সব ক্লাস in.practice.hotel package-এ। IntelliJ-তে
 *  ফোল্ডারটা ওপেন করে এই Main.main() রান করো।
 *
 * ── সবচেয়ে জরুরি নিয়ম: আগে PREDICT, তারপর RUN ──
 * প্রতিটা ধাপ রান করার আগে নিচের নোটে লিখে ফেলো output কী হবে বলে তোমার মনে হয়।
 * তারপর রান করে মেলাও। না মিললে কেন মেলেনি সেটাও এক লাইনে লেখো।
 * (ভিডিওর শেষে স্যার ঠিক এটাই বলেছেন — "पहले खुद से दिमाग लगाओ")
 *
 * ── Part A: Circular Dependency (sec-35 থেকে sec-39, sec-47) ──
 *  A1. BookingService আর RoomService দুজনেই একে অপরকে constructor-এ নেবে।
 *      রান করো — কোন exception? "Application started" কি প্রিন্ট হলো? (sec-36)
 *  A2. দুটোকেই field injection (@Autowired private ...) বানাও। এবার চলে কি? কেন? (sec-38)
 *  A3. আবার constructor-এ ফিরে যাও, কিন্তু BookingService-এর parameter-এ @Lazy দাও।
 *      চলে কি? BookingService কি আসল RoomService পেল, নাকি proxy? RoomService কি
 *      startup-এই তৈরি হলো? এবার RoomService ক্লাসেও @Lazy দাও — "RoomService created"
 *      এখন কোন লাইনের পরে প্রিন্ট হয়? (sec-47)
 *  A4. আসল সমাধান — BookingRegistry বানিয়ে cycle-টাই সরিয়ে দাও (sec-39)।
 *      শেষে Part A এই refactored অবস্থাতেই রাখো, নইলে Part B–D-এর সময় container
 *      চালুই হবে না (একই package স্ক্যান হচ্ছে)।
 *
 * ── Part B: Bean Scope (sec-40 থেকে sec-43) ──
 *  B1. getBean(FrontDesk.class) দুবার নিয়ে == তুলনা করো (singleton)।
 *  B2. getBean(GuestRequest.class) দুবার নিয়ে == তুলনা করো (prototype)।
 *      "GuestRequest created" কতবার, কখন প্রিন্ট হলো — startup-এ না getBean()-এ?
 *  B3. frontDesk.handle() দুবার কল করো। দুবারই কি নতুন GuestRequest id এলো? (ফাঁদ!)
 *
 * ── Part C: Eager vs Lazy (sec-44 থেকে sec-46) ──
 *  C1. InvoiceGenerator-এ @Lazy দাও, CheckoutService-এ এখনই @Component দিও না।
 *      startup-এ "InvoiceGenerator created" প্রিন্ট হয়?
 *  C2. CheckoutService-এ @Component দাও (constructor-এ InvoiceGenerator, কোনো @Lazy
 *      ছাড়া)। এবার startup-এ InvoiceGenerator তৈরি হয় কি? ক্লাসে @Lazy থাকা সত্ত্বেও কেন?
 *  C3. CheckoutService-এর constructor parameter-এ @Lazy দাও। এবার InvoiceGenerator ঠিক
 *      কোন লাইনে তৈরি হয়? (sec-45 — proxy)
 *
 * ── Part D: Spring Singleton ≠ Singleton Design Pattern (sec-42) ──
 *  D1. getBean("deluxeRoom") দুবার, আর getBean("suiteRoom") একবার নাও।
 *      "Room created" মোট কতবার প্রিন্ট হলো? deluxe1 == deluxe2? deluxe1 == suite?
 *
 * ── শেষে ──
 * Lecture 06/PracticeQuestions.pdf-এর ১৪টা output-prediction প্রশ্ন আর
 * Revision Question A–F করো — উত্তর না দেখে, তারপর PDF-এর শেষে answer key মিলিয়ে দেখো।
 */
package in.practice.hotel;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        // TODO: AnnotationConfigApplicationContext(AppConfig.class) দিয়ে context বানাও
        // TODO: ঠিক তার পরেই System.out.println("Application started");
        //   — এই লাইনটা "startup-এ কী তৈরি হলো" আর "পরে কী তৈরি হলো"-র সীমারেখা।
        //     প্রতিটা Part-এ এই লাইনের আগে-পরে কী প্রিন্ট হয় সেটাই আসল শেখা।

        // ── Part A ──
        // TODO: getBean(BookingService.class) নিয়ে book("Room-101") দুবার কল করো
        //   (দ্বিতীয়বার "already booked" আসা উচিত)

        // ── Part B ──
        // TODO B1: FrontDesk দুবার getBean(), == প্রিন্ট করো
        // TODO B2: GuestRequest দুবার getBean(), == প্রিন্ট করো
        // TODO B3: frontDesk.handle() দুবার

        // ── Part C ──
        // TODO: getBean(CheckoutService.class) নিয়ে checkout("Room-101") কল করো

        // ── Part D ──
        // TODO: getBean("deluxeRoom", Room.class) দুবার, getBean("suiteRoom", Room.class) একবার
        //   — দুটো == তুলনা প্রিন্ট করো
    }
}

// ── PREDICT vs ACTUAL নোট ──
// A1  predict: ?            actual: ?
// A2  predict: ?            actual: ?
// A3  predict: ?            actual: ?
// B1  predict: ?            actual: ?
// B2  predict: ?            actual: ?
// B3  predict: ?            actual: ?
// C1  predict: ?            actual: ?
// C2  predict: ?            actual: ?
// C3  predict: ?            actual: ?
// D1  predict: ?            actual: ?
