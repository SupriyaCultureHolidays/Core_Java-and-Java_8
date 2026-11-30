// sec-31-এর User ক্লাসের মতো — constructor-এ primitive/String parameter আছে।
// এখানে @Component দিও না! তবে AppConfig-এ restaurant() @Bean লেখার আগে একবার দিয়ে রান করে
// এররটা নিজের চোখে দেখো, তারপর মুছে দাও। (@Bean আগে থেকে থাকলে একই নামের scanned Bean-কে
// @Bean চুপচাপ override করে দেয়, তখন এরর দেখতে পাবে না।)
// (Spring জানে না name-এ কোন String আর rating-এ কোন double বসাবে — এগুলো Bean নয়।)
// সমাধান: AppConfig-এ @Bean মেথডে নিজে new Restaurant("...", 4.5) বানিয়ে রিটার্ন করা।
package in.practice.food;

public class Restaurant {

    // দুটো private final field: String name, double rating

    // constructor — Restaurant(String name, double rating)
    // — "Restaurant object created: <name>" print করো (কতবার প্রিন্ট হয় সেটা দেখতে)

    // getName(), getRating() — দুটো getter
}

// ── @Component দিয়ে চালানোর পর যে এরর এলো, সেটা এখানে লেখো ──
// -> ?
