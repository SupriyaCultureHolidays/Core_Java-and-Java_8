/*
 * Lecture 06 — Concept Check: Bean Scope, Eager/Lazy, Circular Dependency
 * নোট: spring-boot.html sec-35 থেকে sec-47  ·  সময়: ~২৫ মিনিট
 *
 * রেডি: pom.xml, constructor-এর print লাইন, ShoppingCart-এর id counter, imports।
 *
 * ── লেখো ──
 *  TODO ১. AppConfig — দুটো annotation
 *  TODO ২. Catalog — Bean (ডিফল্ট scope)
 *  TODO ৩. ShoppingCart — Bean, প্রতিবার নতুন অবজেক্ট
 *  TODO ৪. Cashier — singleton Bean, constructor-এ ShoppingCart, checkout()
 *  TODO ৫. ReportGenerator — Bean, কিন্তু lazy
 *  TODO ৬. নিচে main()-এ — container চালু করো
 *  TODO ৭. নিচে main()-এ:
 *          Catalog দুবার নাও → c1 == c2 ছাপো ("c1 == c2 : true/false")
 *          ShoppingCart দুবার নাও → s1 == s2 ছাপো
 *          Cashier নিয়ে checkout() দুবার
 *          শেষে ReportGenerator একবার নাও
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. "--- context ready ---"-এর আগে কোন লাইনগুলো, পরে কোনগুলো? c1 == c2? s1 == s2?
 *         cashier দুবার checkout করলে cart-এর id কি বদলাবে?
 *  ধাপ ২. ShoppingCart থেকে scope-এর annotation মুছো। এবার কতগুলো ShoppingCart তৈরি হবে?
 *  ধাপ ৩. ReportGenerator থেকে lazy-র annotation মুছো। "ReportGenerator created" এবার কোথায় আসবে?
 *  ধাপ ৪. (শুধু ভাবো) ধাপ ১-এ ShoppingCart prototype হওয়া সত্ত্বেও "#1" context ready-র আগেই তৈরি
 *         হলো কেন? checkout() দুবারই একই id দেখাল কেন?
 *  ধাপ ৫. ক) CycleA আর CycleB দুটোকেই Bean বানাও। কী হয়?
 *         খ) CycleA-র constructor parameter-এ @Lazy দাও। এবার? (তবু আসল সমাধান — cycle-টাই না রাখা)
 */
package in.check.scope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        // TODO ৬: container চালু করো
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("--- context ready ---");

        // TODO ৭
        Catalog catalog1 = context.getBean(Catalog.class);
        Catalog catalog2 = context.getBean(Catalog.class);
        System.out.println("catalog1: " + catalog1);
        System.out.println("catalog2: " + catalog2);

        ShoppingCart  cart1 = context.getBean(ShoppingCart.class);
        ShoppingCart  cart2 = context.getBean(ShoppingCart.class);
        System.out.println("cart1: " + cart1);
        System.out.println("cart2: " + cart2);

        Cashier cashier1 =  context.getBean(Cashier.class);
        Cashier cashier2 =  context.getBean(Cashier.class);
        System.out.println("cashier1: " + cashier1);
        cashier1.checkout();
        System.out.println("cashier2: " + cashier2);

        ReportGenerator  reportGenerator = context.getBean(ReportGenerator.class);

    }
}

// ── predict লেখো ──
// ধাপ ১ -> ?
// ধাপ ২ -> ?
// ধাপ ৩ -> ?
// ধাপ ৪ -> ?
// ধাপ ৫ -> ?

/*
 * ═════════════════ উত্তর — নিজে লিখে, রান করার পরে পড়ো ═════════════════
 *
 * আটকে গেলে hint: TODO ৩ → @Component + @Scope("prototype")। TODO ৫
 * → @Component + @Lazy।
 * TODO ৬ → Lecture 05-এর মতোই,
 * AnnotationConfigApplicationContext(AppConfig.class)।
 *
 * ধাপ ১: ShoppingCart #1 created ┐ startup-এ: eager singleton-রা (Cashier,
 * Catalog)
 * Catalog created ┘ আর তাদের dependency। Cashier স্ক্যানে আগে আসে, আর
 * সে ShoppingCart চায় — তাই #1 সবার আগে।
 * --- context ready ---
 * c1 == c2 : true ← singleton: একটাই অবজেক্ট
 * ShoppingCart #2 created
 * ShoppingCart #3 created
 * s1 == s2 : false ← prototype: প্রতিবার নতুন
 * Cashier checking out cart #1
 * Cashier checking out cart #1
 * ReportGenerator created (heavy!) ← lazy: কেউ চাইলে তখন
 *
 * ধাপ ২: ShoppingCart #1 created একবারই, context ready-র আগে। s1 == s2 : true,
 * cashier-ও #1।
 *
 * ধাপ ৩: "ReportGenerator created (heavy!)" এবার "--- context ready ---"-এর আগে
 * — eager singleton।
 * শেষের getBean() শুধু তৈরি থাকা অবজেক্টটা ফেরত দেয়।
 *
 * ধাপ ৪: Cashier eager singleton — startup-এই তৈরি হয়, আর constructor-এ
 * ShoppingCart চায়, তাই container
 * তখনই একটা (#1) বানিয়ে দেয়। prototype মানে "container থেকে চাইলে নতুন" —
 * Cashier চেয়েছে
 * একবারই (তৈরির সময়), তাই সারাজীবন #1-ই রাখে।
 *
 * ধাপ ৫: ক) startup-এ BeanCurrentlyInCreationException —
 * "Is there an unresolvable circular reference?"
 * A বানাতে B লাগে, B বানাতে A লাগে।
 * খ) চলে: "CycleA created", তারপর "CycleB created"। @Lazy থাকায় A আসল B-র বদলে
 * একটা proxy পায়,
 * তাই A আগে তৈরি হতে পারে; তারপর B তৈরির সময় A তো রেডি।
 */
