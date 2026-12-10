/*
 * Lecture 10 — Concept Check: application.properties, @Value, @ConfigurationProperties, Runner
 * নোট: Spring-Boot/Lecture 10/notes/Notes.pdf  ·  সময়: ~২৫ মিনিট
 *
 * রেডি: pom.xml, application.properties (মানগুলো দেখে নাও), getter/setter, print-এর লেখা,
 *       runner-দের run() method-এর ভেতরটা। @Order শুধু দুটো runner-এর output-এর ক্রম ঠিক রাখতে।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main annotation
 *  TODO ২. main()-এ — Boot অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো
 *  TODO ৩. StoreInfo — Bean; name আসবে property "store.name" থেকে
 *  TODO ৪. StoreInfo — city আসবে "store.city" থেকে, না থাকলে "Kolkata" (properties-এ city নেই!)
 *  TODO ৫. PaymentProperties — Bean, আর "payment." দিয়ে শুরু সব property একসাথে এই ক্লাসে বসাও
 *  TODO ৬. StartupRunner — Bean + সেই interface যেটা args দেয় সাধারণ String হিসেবে
 *  TODO ৭. ArgsRunner — Bean + সেই interface যেটা args দেয় ApplicationArguments হিসেবে
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. রান করো। ৫টা লাইন কী আসবে? city? retry — property-র নাম retry-count, field-এর নাম
 *         retryCount — তবু 3 আসবে?
 *  ধাপ ২. PaymentProperties-এ setRetryCount(...) লাইনটা comment করো। retry 0 আসবে, নাকি অন্য কিছু?
 *  ধাপ ৩. StoreInfo-তে ":Kolkata" অংশটা মুছে দাও। কী হবে?
 *  ধাপ ৪. Program arguments দিয়ে চালাও:   --payment.provider=Stripe hello
 *           IntelliJ: Run ▸ Edit Configurations ▸ Program arguments
 *           Terminal: .\mvnw.cmd -q spring-boot:run "-Dspring-boot.run.arguments=--payment.provider=Stripe hello"
 *         ৫টা লাইনই আবার predict করো। provider কোনটা জিতবে — properties-এর Razorpay না Stripe?
 */
package in.check.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
public class ConfigCheckApplication {

    public static void main(String[] args) {
        // TODO ২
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
 *  TODO ১/২ → @SpringBootApplication;
 *             ConfigurableApplicationContext context = SpringApplication.run(ConfigCheckApplication.class, args);
 *  TODO ৩ → @Component; constructor parameter-এ @Value("${store.name}")
 *  TODO ৪ → @Value("${store.city:Kolkata}")   (":"-এর পরেরটা default)
 *  TODO ৫ → @Component + @ConfigurationProperties(prefix = "payment")
 *  TODO ৬ → @Component + implements CommandLineRunner, run()-এর উপরে @Override
 *  TODO ৭ → @Component + implements ApplicationRunner, run()-এর উপরে @Override
 *
 * ধাপ ১:  Store    : Strikes Mart, Kolkata
 *         Payment  : Razorpay | retry=3 | enabled=true | timeout=5000
 *         raw args : []
 *         option payment.provider : null
 *         non-option args         : []
 *   - store.city নেই, তাই default Kolkata।
 *   - retry-count → retryCount মিলে যায় relaxed binding-এর জন্য (kebab-case → camelCase)।
 *   - দুটো runner-ই চলে, কেউ getBean() করেনি — Boot startup শেষে নিজেই ডাকে।
 *
 * ধাপ ২:  APPLICATION FAILED TO START
 *         Failed to bind properties under 'payment' to in.check.config.PaymentProperties:
 *             Property: payment.retry-count ... Reason: No setter found for property: retry-count
 *   - @ConfigurationProperties মান বসায় SETTER দিয়ে। property আছে অথচ setter নেই — Boot চুপচাপ 0
 *     বসায় না, start-এর সময়ই থামিয়ে দেয় (fail fast)।
 *
 * ধাপ ৩:  অ্যাপ start হয় না:  Could not resolve placeholder 'store.city' in value "${store.city}"
 *   - default ছাড়া @Value-এর property না পেলে startup fail। optional মানে সবসময় default দাও।
 *
 * ধাপ ৪:  Store    : Strikes Mart, Kolkata
 *         Payment  : Stripe | retry=3 | enabled=true | timeout=5000
 *         raw args : [--payment.provider=Stripe, hello]
 *         option payment.provider : [Stripe]
 *         non-option args         : [hello]
 *   - command-line argument application.properties-কে override করে — Java code বা properties না
 *     বদলেই মান বদলানো গেল। এটাই externalized configuration।
 *   - CommandLineRunner পায় কাঁচা String array; ApplicationRunner আলাদা করে দেয়:
 *     "--key=value" হলো option, বাকি ("hello") non-option।
 */
