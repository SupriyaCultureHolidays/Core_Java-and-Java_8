/*
 * Lecture 11 — Concept Check: Controller → Service → Repository, @RequestBody, ResponseEntity
 * নোট: spring-boot.html sec-80 থেকে sec-88  ·  সময়: ~২৫ মিনিট
 *
 * রেডি: pom.xml, application.properties, Book (getter/setter), Repository-র ভেতরের Map,
 *       print-এর লেখা, requests/book.json। এখানে DB নেই — Repository একটা Map-এ রাখে।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main annotation
 *  TODO ২. main()-এ — Boot অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো
 *  TODO ৩. repository/BookRepository — data-র স্তরের Bean
 *  TODO ৪. service/BookService — business স্তরের Bean, BookRepository constructor injection,
 *          createBook()-এ repository দিয়ে save
 *  TODO ৫. controller/BookController — JSON ফেরত দেওয়া controller, সব URL শুরু "/api/books" দিয়ে
 *  TODO ৬. BookController — BookService constructor injection, createBook()-এ service দিয়ে save
 *  TODO ৭. BookController — createBook() হবে POST /api/books/create-এর handler; book আসবে
 *          request-এর JSON body থেকে; ফেরত দাও status 201 (CREATED) + body
 *
 * ── Request পাঠানো ──
 *  Postman: POST  http://localhost:8080/api/books/create
 *           Body ▸ raw ▸ JSON ▸ requests/book.json-এর লেখা paste করো
 *  Terminal (ConceptCheck ফোল্ডারে; PowerShell-এ "curl" না, "curl.exe" লেখো):
 *    curl.exe -i -X POST http://localhost:8080/api/books/create -H "Content-Type: application/json" -d "@requests/book.json"
 *  -i দিলে প্রথম লাইনে status code দেখা যায় (যেমন HTTP/1.1 201)।
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. অ্যাপ চালাও, book.json POST করো। status কত? body-তে কী কী আসবে (id?)?
 *         console-এ Controller/Service/Repository-র লাইনগুলো কোন ক্রমে?
 *  ধাপ ২. createBook()-এর parameter থেকে @RequestBody সরাও, আবার POST। body আর console-এ কী আসবে?
 *  ধাপ ৩. browser-এ খোলো  http://localhost:8080/api/books/create  (browser মানে GET)। কী আসবে?
 *  ধাপ ৪. model/Book-এ getPrice() method comment করো। response JSON-এ কী বদলাবে?
 *  ধাপ ৫. pom.xml-এ data-jpa-র comment তুলে দাও (Maven reload), চালাও। অ্যাপ start হবে?
 *         না হলে — TODO ১-এর annotation-কে বানাও
 *           @SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
 *         (import: org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration) — এবার?
 */
package in.check.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
@SpringBootApplication
public class BookApiApplication {

    public static void main(String[] args) {
        // TODO ২
        SpringApplication.run(BookApiApplication.class, args);

        System.out.println("Book API ready on http://localhost:8080");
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
 *  TODO ১/২ → @SpringBootApplication;
 *             ConfigurableApplicationContext context = SpringApplication.run(BookApiApplication.class, args);
 *  TODO ৩ → @Repository        TODO ৪ → @Service + private final field + constructor; bookRepository.save(book)
 *  TODO ৫ → @RestController + @RequestMapping("/api/books")
 *  TODO ৭ → @PostMapping("/create"), parameter-এ @RequestBody Book book,
 *           return ResponseEntity.status(HttpStatus.CREATED).body(created);
 *
 * ধাপ ১:  HTTP/1.1 201
 *         {"author":"Robert Martin","id":1,"price":450,"title":"Clean Code"}
 *   console:  Controller: request in, title = Clean Code
 *              -> Service: in
 *               -> Repository: saving
 *              <- Service: out
 *             Controller: response out
 *   - JSON → Book বানাল Jackson (@RequestBody দেখে), Book → JSON-ও Jackson। key-গুলো abc ক্রমে আসে
 *     (Boot 4-এর Jackson 3-এর default) — ক্রম নিয়ে মাথা ঘামিও না।
 *   - id request-এ ছিল না, Repository বসিয়েছে। ক্রম = Controller → Service → Repository → ফিরে আসা।
 *
 * ধাপ ২:  HTTP/1.1 201
 *         {"author":null,"id":1,"price":0,"title":null}      console: title = null
 *   - @RequestBody না থাকলে Spring body পড়েই না। Book বানায় খালি (null, int-এর 0)। কোনো error নেই —
 *     তাই এই ভুলটা চোখে পড়ে না।
 *
 * ধাপ ৩:  HTTP 405 Method Not Allowed   (response header-এ: Allow: POST)
 *   - path মিলেছে, কিন্তু method মেলেনি। @PostMapping শুধু POST নেয়। একই path-এ @GetMapping থাকলে
 *     সেটা আলাদা endpoint হতো — তাই POST /api/books আর GET /api/books একসাথে থাকতে পারে।
 *
 * ধাপ ৪:  {"author":"Robert Martin","id":1,"title":"Clean Code"}   — "price" নেই
 *   - Jackson JSON বানায় getter দেখে। getter নেই → field JSON-এ যায় না (setter আছে বলে request
 *     থেকে মান ঠিকই এসেছিল)।
 *
 * ধাপ ৫:  APPLICATION FAILED TO START
 *         Failed to configure a DataSource: 'url' attribute is not specified and no embedded
 *         datasource could be configured.   Reason: Failed to determine a suitable driver class
 *   - classpath-এ JPA এল → auto-configuration DataSource বানাতে চাইল → DB-র url দেওয়া নেই → fail।
 *   - exclude দিলে অ্যাপ আবার চলে ("Book API ready...")। এটা সাময়িক সমাধান; আসল সমাধান
 *     application.properties-এ DB-র url/username/password দেওয়া (Lecture 12)।
 */
