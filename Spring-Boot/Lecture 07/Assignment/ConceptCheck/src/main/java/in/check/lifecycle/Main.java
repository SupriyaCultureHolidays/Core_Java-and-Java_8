/*
 * Lecture 07 — Concept Check: Bean Lifecycle (@PostConstruct, @PreDestroy, prototype)
 * নোট: spring-boot.html sec-48 থেকে sec-57  ·  সময়: ~২৫ মিনিট
 *
 * রেডি: pom.xml (spring-context + jakarta.annotation-api), imports, print-এর লেখা, PrintJob-এর method।
 *
 * ── লেখো ──
 *  TODO ১. AppConfig — দুটো annotation
 *  TODO ২. Database — Bean
 *  TODO ৩. ProductCache — Bean, Database-কে FIELD injection দিয়ে নাও
 *  TODO ৪. ProductCache — initialization callback (cache ভরা)
 *  TODO ৫. ProductCache — destruction callback (cache খালি)
 *  TODO ৬. PrintJob — prototype Bean, দুটো method-কে callback বানাও
 *  TODO ৭. নিচে main()-এ — container চালু করো। শেষে close() ডাকতে হবে — কোন type নিলে close() পাবে?
 *  TODO ৮. নিচে main()-এ — ProductCache নিয়ে "3. using bean    - " + get(1) ছাপো;
 *          PrintJob দুবার নাও; তারপর "--- closing context ---" ছাপো আর container বন্ধ করো
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. রান করো। সব লাইন কোন ক্রমে আসবে? constructor-এ database null না ready? callback-এ?
 *         PrintJob-এর "@PreDestroy" লাইন কবার আসবে?
 *  ধাপ ২. শেষের close() লাইনটা কমেন্ট করো। কোন লাইনটা হারিয়ে যাবে?
 *  ধাপ ৩. (শুধু ভাবো) cache ভরার কাজটা constructor-এ সরালে কী হতো? তাহলে @PostConstruct কেন?
 *  ধাপ ৪. ProductCache-এ @Lazy দাও, আর main()-এ ProductCache নিয়ে কাজ করা লাইনগুলো কমেন্ট করো।
 *         "1." "2." "4." — কোনগুলো আসবে?
 */
package in.check.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        // TODO ৭
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        ProductCache productCache = context.getBean(ProductCache.class);
        System.out.println(productCache.get(1));

        System.out.println("--- context ready ---");
        PrintJob printJob1 = context.getBean(PrintJob.class);
        PrintJob printJob2 = context.getBean(PrintJob.class);
        System.out.println(printJob1 == printJob2);

        // TODO ৮
        context.close();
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
 * TODO ৩ → field-এর উপরে @Autowired TODO ৪/৫ → method-এর উপরে @PostConstruct
 * / @PreDestroy
 * TODO ৬ → @Component + @Scope("prototype")
 * TODO ৭ → ApplicationContext-এ close() নেই; তার child interface
 * ConfigurableApplicationContext-এ আছে —
 * ConfigurableApplicationContext context = new
 * AnnotationConfigApplicationContext(AppConfig.class);
 *
 * ধাপ ১: 1. constructor - database is null
 * 2. @PostConstruct - database is ready, loading cache
 * --- context ready ---
 * 3. using bean - Product-1
 * PrintJob #1 @PostConstruct
 * PrintJob #2 @PostConstruct
 * --- closing context ---
 * 4. @PreDestroy - cache cleared
 * ক্রম = lifecycle: constructor → dependency inject → @PostConstruct → ব্যবহার
 * → @PreDestroy।
 * Field injection constructor চলার পরে হয়, তাই constructor-এ database null।
 * PrintJob-এর @PreDestroy একবারও আসে না — prototype-কে Spring হাতে দিয়ে
 * দেওয়ার পর আর manage
 * করে না (destroy callback নেই); ওগুলো পরে Garbage Collector মুছবে।
 *
 * ধাপ ২: "4. @PreDestroy" আর আসে না। destroy callback চলে container বন্ধ হওয়ার
 * সময়; close() না ডাকলে
 * প্রোগ্রাম এমনিই শেষ হয়ে যায়।
 *
 * ধাপ ৩: constructor-এ database.load(...) ডাকলে NullPointerException — তখনও
 * database inject হয়নি।
 * 
 * @PostConstruct চলে সব dependency আসার পরে, তাই init-এর কাজ সেখানে। আর ভারী
 * কাজ constructor
 * থেকে দূরে রাখাও ভালো অভ্যাস।
 *
 * ধাপ ৪: "1." "2." "3." "4." — কোনোটাই আসে না। Lazy Bean-কে কেউ চায়নি, তাই
 * কখনো তৈরিই হয়নি — আর যা
 * তৈরি হয়নি তার destroy-ও নেই। (PrintJob-এর লাইনগুলো আগের মতোই আসে।)
 */
