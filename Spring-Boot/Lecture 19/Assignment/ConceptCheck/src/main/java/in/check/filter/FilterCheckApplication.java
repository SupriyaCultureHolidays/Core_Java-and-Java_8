/*
 * Lecture 19 — Concept Check: Filter, chain.doFilter(), short-circuit (401), @Order, try-finally
 * নোট: spring-boot.html-এ Lecture 19-এর সেকশনগুলো  ·  সময়: ~২০–২৫ মিনিট
 *
 * রেডি: HelloController (/api/hello আর /api/boom — দ্বিতীয়টা ইচ্ছে করে exception ছোড়ে),
 *       দুই filter-এর doFilter() method-এর signature, HTTP cast, সব print লাইন, port 8119।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main annotation
 *  TODO ২. main()-এ — Boot অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো
 *  TODO ৩. filter/ApiKeyFilter — ক্লাসটাকে Servlet Filter বানাও, Spring bean বানাও, chain-এ ১ নম্বরে রাখো
 *  TODO ৪. filter/ApiKeyFilter — header "x-api-key" না থাকলে বা "secret123" না হলে:
 *          401 + JSON {"message":"Invalid or missing API key"} লিখে সেখানেই থামো
 *  TODO ৫. filter/ApiKeyFilter — key ঠিক থাকলে request-কে সামনে পাঠাও
 *  TODO ৬. filter/TimingFilter — TODO ৩-এর মতো, কিন্তু chain-এ ২ নম্বরে
 *  TODO ৭. filter/TimingFilter — chain-এ পাঠানোর আগে response-এ "X-Request-ID" header (random UUID)
 *  TODO ৮. filter/TimingFilter — request সামনে পাঠাও, আর "after" লাইন যেন সবসময় চলে —
 *          ভেতরে exception হলেও
 *
 * ── Request পাঠানো ── (Postman, requests/filter-check.http, বা PowerShell-এ curl.exe)
 *  curl.exe -i http://localhost:8119/api/hello -H "x-api-key: secret123"     ← key সহ
 *  curl.exe -i http://localhost:8119/api/hello                               ← key ছাড়া
 *  curl.exe -i http://localhost:8119/api/boom  -H "x-api-key: secret123"
 *  (প্রতিবার console-এর filter লাইনগুলো আর response-এর status/header দুটোই দেখো)
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. key সহ আর key ছাড়া /api/hello। দুইবারই console-এ কোন লাইনগুলো কোন ক্রমে আসবে?
 *         status কত? key ছাড়া request-এ Controller চলবে? "ApiKeyFilter after" আসবে?
 *  ধাপ ২. @Order দুটো উল্টে দাও (ApiKeyFilter = 2, TimingFilter = 1)। key ছাড়া /api/hello —
 *         console-এ এখন কী কী আসে? 401 response-এ X-Request-ID header থাকবে?
 *  ধাপ ৩. (order ফিরিয়ে) TimingFilter-এ শুধু chain.doFilter(...) লাইনটা comment করো।
 *         key সহ /api/hello — status কত? body-তে "Hello" আসবে? "Controller" print হবে?
 *  ধাপ ৪. (কোনো বদল না) key সহ /api/boom। কোন কোন "after" লাইন print হবে?
 *         TimingFilter কোন status লিখবে, আর client কোন status পাবে?
 *  ধাপ ৫. TimingFilter-এ X-Request-ID-র setHeader লাইনটা chain.doFilter(...)-এর ঠিক পরে
 *         (try-এর ভেতরে) সরাও। key সহ /api/hello — response-এ X-Request-ID আসবে?
 */
package in.check.filter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
public class FilterCheckApplication {

    public static void main(String[] args) {
        // TODO ২

        System.out.println("Filter check ready on http://localhost:8119");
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
 * আটকে গেলে hint:
 *  TODO ১, ২ → @SpringBootApplication;  ConfigurableApplicationContext context = SpringApplication.run(...)
 *  TODO ৩ → class-এর উপরে @Component আর @Order(1);  class ApiKeyFilter implements Filter
 *           (jakarta.servlet.Filter — javax না) — তারপর doFilter-এর উপরে @Override দিতে পারো
 *  TODO ৪ → httpRequest.getHeader("x-api-key") → null বা ভুল হলে setStatus(SC_UNAUTHORIZED),
 *           setContentType("application/json"), getWriter().write(...), তারপর return;
 *  TODO ৫ → chain.doFilter(request, response);
 *  TODO ৬ → @Component @Order(2) ... implements Filter
 *  TODO ৭ → httpResponse.setHeader("X-Request-ID", UUID.randomUUID().toString());
 *  TODO ৮ → try { chain.doFilter(request, response); } finally { ...রেডি দুই লাইন... }
 *
 * ধাপ ১:  key সহ → 200 "Hello", response-এ X-Request-ID header
 *           ApiKeyFilter  before  /api/hello
 *             TimingFilter  before  GET /api/hello
 *                 Controller
 *             TimingFilter  after   status=200 (… ms)
 *           ApiKeyFilter  after
 *         key ছাড়া → 401 {"message":"Invalid or missing API key"}, X-Request-ID নেই
 *           ApiKeyFilter  before  /api/hello          ← শুধু এই একটা লাইন
 *   - "before" অংশ order অনুযায়ী (১ → ২), "after" অংশ উল্টো (২ → ১) — পেঁয়াজের খোসার মতো।
 *   - key ছাড়া ApiKeyFilter chain.doFilter() ডাকেনি, return করেছে → TimingFilter,
 *     DispatcherServlet, Controller কেউ চলেনি; "after" লাইনেও পৌঁছায়নি।
 *
 * ধাপ ২:  key ছাড়া → 401, আর এবার response-এ X-Request-ID আছে
 *             TimingFilter  before  GET /api/hello
 *           ApiKeyFilter  before  /api/hello
 *             TimingFilter  after   status=401 (… ms)
 *   - Timing এখন বাইরের খোসা: সে আগে চলে header বসায়, তারপর ApiKeyFilter ভেতরে আটকায়;
 *     chain ফিরে এলে Timing 401 log করে। অর্থাৎ reject হওয়া request-ও log হলো।
 *     কোন filter আগে থাকবে — সেটা আমাদের সিদ্ধান্ত, তাই @Order লিখে দিতে হয়।
 *
 * ধাপ ৩:  200, body ফাঁকা (Content-Length: 0), X-Request-ID আছে; "Controller" print হয় না
 *           ApiKeyFilter  before … → TimingFilter before … → TimingFilter after status=200 → ApiKeyFilter after
 *   - chain.doFilter() না ডাকলে request ওখানেই শেষ। 401 লিখিনি বলে status ডিফল্ট 200 —
 *     client ভাবে সব ঠিক, অথচ কিছুই হয়নি। আটকাতে চাইলে status/body নিজে লিখে return করো (TODO ৪)।
 *
 * ধাপ ৪:  client পায় 500 (Spring-এর error JSON, path "/api/boom")
 *           ApiKeyFilter  before  /api/boom
 *             TimingFilter  before  GET /api/boom
 *                 Controller (boom)
 *             TimingFilter  after   status=200 (… ms)      ← finally চলেছে
 *           (তারপর ERROR log + IllegalStateException: boom)
 *           "ApiKeyFilter  after" আসেনি
 *   - exception chain.doFilter() থেকে উপরে উঠে এসেছে। TimingFilter-এর finally তবু চলেছে;
 *     ApiKeyFilter-এর after লাইন try-finally-র ভেতরে নেই, তাই skip হয়ে গেল।
 *   - status=200 কেন? filter থেকে exception বেরিয়ে যাওয়ার পরে Tomcat সেটা ধরে 500 বসায়
 *     আর /error-এ পাঠায় — finally চলার সময় 500 তখনও লেখা হয়নি। আর /error-এর ভেতরের
 *     যাত্রায় আমাদের filter দুটো আবার চলেনি (সাধারণ Filter bean শুধু মূল REQUEST-এ চলে)।
 *
 * ধাপ ৫:  200 "Hello", কিন্তু X-Request-ID header নেই!  (console আগের মতোই)
 *   - Controller-এর "Hello" লেখার সময় response flush হয়ে client-এর দিকে চলে গেছে (committed)।
 *     তারপর setHeader() ডাকলে কোনো error হয় না, চুপচাপ ignore হয়। যে header অবশ্যই চাই,
 *     সেটা chain.doFilter()-এর আগে বসাও; পরের অংশ log/সময় মাপার জন্য।
 */
