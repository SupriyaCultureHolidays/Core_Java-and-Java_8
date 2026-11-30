/*
 * Lecture 02 — Concept Check: প্রথম Spring Boot App (@RestController, @GetMapping, port)
 * নোট: spring-boot.html sec-5 থেকে sec-8  ·  সময়: ~২০ মিনিট
 *
 * প্রজেক্ট রেডি (Spring Initializr-এর মতো) — HelloApplication.java-য় হাত দিতে হবে না।
 * তুমি শুধু এই ফাইলের TODO-গুলো লিখবে, তারপর ধাপগুলো করবে।
 *
 * ── লেখো ──
 *  TODO ১. ক্লাসটাকে এমন বানাও যাতে Spring একে web request-এর জন্য চেনে।
 *  TODO ২. GET /hello  → "Hello from Spring Boot!" রিটার্ন করবে।
 *  TODO ৩. GET /about  → "<h1>About Me</h1><p>Learning Spring step by step.</p>" রিটার্ন করবে।
 *
 * ── তারপর: আগে predict লেখো → HelloApplication.main() রান করো → ব্রাউজারে মেলাও ──
 *  (কোড বা properties বদলালে অ্যাপ stop করে আবার রান করতে হয়। প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও।)
 *  ধাপ ১. http://localhost:8080/hello আর /about খোলো। /about-এ লেখাটা বড় heading হয়ে আসবে কেন?
 *  ধাপ ২. application.properties-এ server.port=9090 আনকমেন্ট করো। এবার 8080 আর 9090 — কোনটা চলবে?
 *  ধাপ ৩. /hello-র mapping বদলে "hi" করো। /hello আর /hi-তে কী হবে?
 *  ধাপ ৪. TODO ১-এর annotation-টা মুছে দাও। /hello-তে কী হবে? কেন?
 *  ধাপ ৫. http://localhost:8080/xyz খোলো (যে endpoint নেই)। কী দেখায়? ধাপ ২-এর 8080-এর সাথে পার্থক্য কী?
 */
package in.check.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// TODO ১
public class HelloController {

    // TODO ২

    // TODO ৩
}

// ── predict লেখো ──
// ধাপ ১ -> ?
// ধাপ ২ -> ?
// ধাপ ৩ -> ?
// ধাপ ৪ -> ?
// ধাপ ৫ -> ?

/* ═════════════════ উত্তর — নিজে লিখে, রান করার পরে পড়ো ═════════════════
 *
 * আটকে গেলে hint: TODO ১ → @RestController।  TODO ২/৩ → public String মেথড, উপরে @GetMapping("hello")।
 *
 * ধাপ ১:  /hello → "Hello from Spring Boot!"।  /about → বড় "About Me" heading আর তার নিচে লেখা।
 *         মেথড যে String রিটার্ন করে সেটাই HTTP response-এর body; ব্রাউজার <h1> ট্যাগ দেখে
 *         সেটাকে HTML হিসেবে render করে।
 *
 * ধাপ ২:  শুধু 9090 চলে। 8080-এ "This site can't be reached" — ওই port-এ এখন কোনো server শুনছে না।
 *         port হলো একই কম্পিউটারে কোন অ্যাপ্লিকেশন request পাবে তার ঠিকানা।
 *
 * ধাপ ৩:  /hi → "Hello from Spring Boot!"। /hello → 404 (Whitelabel Error Page)।
 *         URL-এর path আর মেথডের নাম আলাদা জিনিস — মেলায় @GetMapping-এর ভেতরের লেখা।
 *
 * ধাপ ৪:  /hello → 404। @RestController ছাড়া Spring এই ক্লাসকে চেনেই না (Bean-ই হয় না), তাই
 *         ভেতরের @GetMapping-ও কেউ দেখে না — এটা এখন শুধু একটা সাধারণ Java ক্লাস।
 *
 * ধাপ ৫:  Whitelabel Error Page, status 404 — server চলছে, কিন্তু ওই path-এর জন্য কোনো মেথড নেই।
 *         ধাপ ২-এর "site can't be reached"-এ server-ই ছিল না।
 */
