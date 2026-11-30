/*
 * Lecture 03 — Concept Check: Maven (pom.xml, dependency, .m2, build lifecycle)
 * নোট: spring-boot.html sec-9 থেকে sec-15  ·  সময়: ~১৫ মিনিট
 *
 * প্রজেক্ট রেডি। আসল কাজ pom.xml আর টার্মিনালে। প্রজেক্ট ফোল্ডারে (mvn ইনস্টল না থাকলেও চলে):
 *     .\mvnw.cmd <command>        (PowerShell)
 *
 * ── লেখো ──
 *  TODO ১. pom.xml-এ org.json dependency যোগ করো (pom.xml-এর ভেতরে লেখা আছে কীভাবে)।
 *  TODO ২. নিচে import আনকমেন্ট করো, আর main()-এ একটা JSONObject বানিয়ে "name" ও "course"
 *          দুটো key বসিয়ে print করো।
 *
 * ── তারপর: আগে predict → চালাও → মেলাও ──
 *  ধাপ ১. App.main() রান করো। কী ছাপবে? JSONObject ক্লাসটা আমরা লিখিনি — এলো কোথা থেকে?
 *  ধাপ ২. .\mvnw.cmd clean   তারপর   .\mvnw.cmd package
 *         target/-এ কী কী তৈরি হলো? .jar ফাইলের নাম কী হবে (pom.xml দেখে predict করো)?
 *  ধাপ ৩. খোলো:  C:\Users\<তুমি>\.m2\repository\org\json\json\
 *         কোন ফোল্ডার আছে? pom.xml-এ version 20250107 করে reload করো — .m2-তে কী বদলাল?
 *  ধাপ ৪. pom.xml থেকে পুরো <dependency> ব্লক মুছে দাও। তারপর:
 *         ক)  .\mvnw.cmd compile         — কী হয়?
 *         খ)  .\mvnw.cmd clean compile   — এবার? দুটোর ফল আলাদা কেন?
 *         (কাজ শেষে dependency ফিরিয়ে দাও)
 */
package in.check.maven;

// import org.json.JSONObject;

public class App {

    public static void main(String[] args) {
        // TODO ২
    }
}

// ── predict লেখো ──
// ধাপ ১ -> ?
// ধাপ ২ -> ?
// ধাপ ৩ -> ?
// ধাপ ৪ -> ?

/* ═════════════════ উত্তর — নিজে লিখে, চালানোর পরে পড়ো ═════════════════
 *
 * আটকে গেলে hint: TODO ২ → new JSONObject(), তারপর .put("name", ...) আর .put("course", ...),
 *                  শেষে System.out.println(সেই অবজেক্ট)।
 *
 * ধাপ ১:  {"name":"...","course":"..."} — key-র ক্রম আগে-পরে হতে পারে।
 *         JSONObject এসেছে pom.xml-এর dependency থেকে — Maven সেটা ডাউনলোড করে classpath-এ দিয়েছে।
 *
 * ধাপ ২:  clean → target/ মুছে যায়। package → lifecycle-এর আগের ধাপগুলো (validate, compile, test)
 *         নিজে থেকেই চলে, তারপর target/-এ আসে classes/ আর l03-concept-check-1.0-SNAPSHOT.jar
 *         (নাম = artifactId-version.jar)।
 *
 * ধাপ ৩:  .m2\repository\org\json\json\20250517\ — path-টা হুবহু groupId/artifactId/version।
 *         version বদলালে পাশে নতুন 20250107\ ফোল্ডার আসে; পুরনোটাও থেকে যায় (local repository
 *         একবার নামানো জিনিস cache করে রাখে, আবার নামায় না)।
 *
 * ধাপ ৪:  ক) অবাক করার মতো — সফল! কোড বদলায়নি আর target/classes-এ আগের compile করা .class আছে,
 *            তাই Maven আবার compile-ই করে না (incremental build)।
 *         খ) clean আগে target/ মুছে দেয়, তাই এবার সত্যিই compile হয় → fail:
 *            "package org.json does not exist"।
 *         শিক্ষা: অদ্ভুত build সমস্যায় প্রথম চেষ্টা — clean করে আবার build।
 */
