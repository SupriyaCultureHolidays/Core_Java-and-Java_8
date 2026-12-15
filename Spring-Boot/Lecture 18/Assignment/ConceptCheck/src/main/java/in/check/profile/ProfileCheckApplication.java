/*
 * Lecture 18 — Concept Check: Profile-specific properties/YAML, spring.profiles.active ও @Profile
 * নোট: Spring-Boot/Lecture 18/notes/Notes.pdf  ·  সময়: ~২০–২৫ মিনিট  ·  চালানোর নিয়ম: README.md
 *
 * রেডি: pom.xml, application.properties (common মান), application-prod.properties (একটা নমুনা),
 *       NotificationService interface, দুটো implementation-এর send(), GreetRunner-এর print-গুলো।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main annotation
 *  TODO ২. main()-এ — Boot অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো
 *  TODO ৩. DummyNotificationService — Bean, কিন্তু শুধু "dev" আর কোনো profile না দিলে (default) তৈরি হবে
 *  TODO ৪. RealNotificationService — Bean, কিন্তু শুধু "prod" profile-এ তৈরি হবে
 *  TODO ৫. GreetRunner — message ← "app.welcome.message", code ← "app.welcome.code"
 *  TODO ৬. GreetRunner — users ← "app.welcome.users" (comma দিয়ে লেখা, List<String>-এ আসবে)
 *  TODO ৭. application-dev.properties — app.welcome.message-এর dev মান লেখো:
 *          DEV: Hello, welcome to my application
 *  TODO ৮. application-staging.yml — একই key, YAML-এর nested ফরম্যাটে (dot নয়, indentation):
 *          STAGING: Hello, welcome to my application
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও, ধাপ ৪-এর fix ছাড়া) ──
 *  ধাপ ১. কোনো profile ছাড়াই চালাও। ৫টা লাইন কী আসবে? "active profiles" লাইনে কী ছাপবে —
 *         আর তা হলে Dummy-টাই বা কেন বেছে নেওয়া হলো?
 *  ধাপ ২. dev দিয়ে চালাও। কোন লাইন বদলাবে, কোনগুলো একই থাকবে? code/users তো dev ফাইলে নেই!
 *  ধাপ ৩. prod দিয়ে চালাও। message আর notification — দুটোই কি বদলাবে? কেন দুটো আলাদা কারণে?
 *  ধাপ ৪. staging দিয়ে চালাও। message কোথা থেকে আসবে? অ্যাপ কি আদৌ start হবে?
 *         তারপর এক লাইন বদলে ঠিক করো (staging-এ Dummy চাই) আর আবার চালাও।
 *  ধাপ ৫. application.properties-এর শেষ লাইন "#spring.profiles.active=dev"-এর # তুলে দাও।
 *         (ক) কোনো flag ছাড়া চালাও — কোন profile?  (খ) prod flag দিয়ে চালাও — কে জিতবে,
 *         ফাইলের dev না বাইরের prod? শেষে # ফিরিয়ে দাও।
 *  বোনাস. --spring.profiles.active=dev,prod — দুটো profile একসাথে। কী হবে?
 */
package in.check.profile;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
public class ProfileCheckApplication {

    public static void main(String[] args) {
        // TODO ২
    }
}

// ── predict লেখো ──
// ধাপ ১ -> ?
// ধাপ ২ -> ?
// ধাপ ৩ -> ?
// ধাপ ৪ -> ?
// ধাপ ৫ -> ?
// বোনাস -> ?

/*
 * ═════════════════ উত্তর — নিজে লিখে, রান করার পরে পড়ো ═════════════════
 *
 * আটকে গেলে hint:
 *  TODO ১/২ → @SpringBootApplication;
 *             ConfigurableApplicationContext context = SpringApplication.run(ProfileCheckApplication.class, args);
 *  TODO ৩ → @Service + @Profile({"dev", "default"})
 *  TODO ৪ → @Service + @Profile("prod")
 *  TODO ৫ → @Value("${app.welcome.message}") আর @Value("${app.welcome.code}")
 *  TODO ৬ → @Value("${app.welcome.users}") — comma-separated মান Spring নিজেই List-এ ভাঙে
 *  TODO ৭ → app.welcome.message=DEV: Hello, welcome to my application
 *  TODO ৮ → app:
 *             welcome:
 *               message: "STAGING: Hello, welcome to my application"
 *           (২ space করে indentation, tab নয়; ":"-এর পরে একটা space। মানে ":" আছে বলে quote দেওয়া)
 *
 * ধাপ ১:  active profiles : []
 *         message         : LOCAL: Hello, welcome to my application
 *         code            : 200
 *         users           : [Aditya, Rohit, Rohan, Sohan]
 *         notification    : DUMMY notification (nothing sent)
 *   - কেউ profile active করেনি, তাই getActiveProfiles() ফাঁকা। কিন্তু তখন Spring "default" নামের
 *     profile ধরে নেয় — Dummy-র @Profile-এ "default" আছে বলেই সে Bean হলো। শুধু common ফাইল পড়া হলো।
 *
 * ধাপ ২:  active profiles : [dev]
 *         message         : DEV: Hello, welcome to my application
 *         code            : 200
 *         users           : [Aditya, Rohit, Rohan, Sohan]
 *         notification    : DUMMY notification (nothing sent)
 *   - application.properties + application-dev.properties দুটোই পড়া হয়। একই key (message) হলে
 *     profile ফাইল জেতে; যে key dev-এ নেই (code, users) সেটা common ফাইল থেকেই আসে।
 *
 * ধাপ ৩:  active profiles : [prod]
 *         message         : PROD: Hello, welcome to my application
 *         code            : 200
 *         users           : [Aditya, Rohit, Rohan, Sohan]
 *         notification    : REAL notification sent to user
 *   - message বদলাল profile ফাইলের জন্য (মান বদল); notification বদলাল @Profile-এর জন্য
 *     (কোন Bean তৈরি হবে সেটা বদল)। Java code এক লাইনও বদলায়নি।
 *
 * ধাপ ৪:  APPLICATION FAILED TO START
 *         Parameter 0 of constructor in in.check.profile.GreetRunner required a bean of type
 *         'in.check.profile.NotificationService' that could not be found.
 *   - staging-এর জন্য YAML ফাইল আছে, কিন্তু কোনো NotificationService-এর @Profile-এ "staging" নেই →
 *     একটাও Bean নেই → injection fail। Fix: Dummy-তে @Profile({"dev", "default", "staging"})।
 *     তারপর: active profiles : [staging]
 *             message         : STAGING: Hello, welcome to my application   ← .yml profile ফাইল থেকে
 *             code            : 200
 *             users           : [Aditya, Rohit, Rohan, Sohan]
 *             notification    : DUMMY notification (nothing sent)
 *
 * ধাপ ৫:  (ক) active profiles : [dev]  — message DEV, notification DUMMY
 *         (খ) active profiles : [prod] — message PROD, notification REAL
 *   - ফাইলের ভেতরের spring.profiles.active একটা default মাত্র; command-line argument (বা
 *     SPRING_PROFILES_ACTIVE environment variable) তাকে override করে। তাই production-এ profile
 *     JAR-এর ভেতরে hardcode না করে বাইরে থেকে দেওয়া হয় — একই JAR, আলাদা environment।
 *
 * বোনাস:  APPLICATION FAILED TO START
 *         Parameter 0 of constructor in in.check.profile.GreetRunner required a single bean, but 2 were found:
 *   - dev-এর জন্য Dummy, prod-এর জন্য Real — দুটোই Bean হয়ে গেল, তাই আবার "২টা পেলাম" সমস্যা।
 *     একসাথে একাধিক profile active করা যায়, কিন্তু @Profile-গুলো যেন একে অপরকে কাটাকাটি না করে।
 */
