/*
 * Lecture 12 — Concept Check: JpaRepository দিয়ে CRUD, @PathVariable, findById() ও Optional
 * নোট: spring-boot.html sec-89 থেকে sec-98  ·  সময়: ~২৫ মিনিট
 *
 * রেডি: pom.xml (web + data-jpa + H2), application.properties, Book-এর field/getter/setter,
 *       Service-এর constructor, Controller-এর create আর getAll, requests/*.json।
 *       Lecture 11-এর তিন স্তর (Controller → Service → Repository) আগে থেকেই জোড়া।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main annotation
 *  TODO ২. main()-এ — Boot অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো
 *  TODO ৩. entity/Book — এটা DB-র table হবে; id হবে primary key
 *  TODO ৪. repository/BookRepository — query না লিখে CRUD পাওয়ার জন্য কোন interface extend করবে?
 *          (generic-এ দুটো type: কোন entity, আর তার id-র type)
 *  TODO ৫. service/BookService — createBook, getBook (না পেলে null), getAllBooks
 *  TODO ৬. service/BookService — updateBook (খোঁজো → নতুন মান বসাও → save), deleteBook
 *  TODO ৭. controller/BookController — getBook, updateBook, deleteBook-কে endpoint বানাও;
 *          id আসবে URL-এর path থেকে:  /get/1   /update/1   /delete/1
 *
 * ── Request পাঠানো ── (Postman, বা ConceptCheck ফোল্ডার থেকে PowerShell-এ curl.exe)
 *  POST   curl.exe -i -X POST http://localhost:8080/api/books/create -H "Content-Type: application/json" -d "@requests/book1.json"
 *  GET    curl.exe -i http://localhost:8080/api/books/get/1          (browser-এও খোলা যায়)
 *  GET    curl.exe -i http://localhost:8080/api/books/getAll
 *  PUT    curl.exe -i -X PUT http://localhost:8080/api/books/update/1 -H "Content-Type: application/json" -d "@requests/book1-update.json"
 *  DELETE curl.exe -i -X DELETE http://localhost:8080/api/books/delete/1
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. অ্যাপ চালাও। শুরুতেই console-এ কোন SQL আসবে? তারপর উপরের ৫টা request ক্রমে পাঠাও,
 *         শেষে আরেকবার get/1 আর getAll। প্রতিটার status কত? প্রতিটায় console-এ কোন SQL?
 *         (POST-এর সময় INSERT-এর আগে কিছু আসে কি?)
 *  ধাপ ২. অ্যাপ restart করো। book1.json POST করো, তারপর book1-update.json-ও /create-এ POST করো
 *         (দুটোতেই "id": 1)। দ্বিতীয়টায় error আসবে? status কত? getAll-এ কয়টা book?
 *  ধাপ ৩. application.properties-এ ddl-auto=create-drop-কে none করো, চালিয়ে POST করো। কী হবে?
 *  ধাপ ৪. একটা book POST করে তারপর পাঠাও:  /get?id=1  আর  /get/999
 *         দুটোই কি একই কারণে fail করবে? response body মিলিয়ে দেখো।
 */
package in.check.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
@SpringBootApplication
public class BookJpaApplication {

    public static void main(String[] args) {
        // TODO ২
        SpringApplication.run(BookJpaApplication.class, args);

        System.out.println("Book API ready on http://localhost:8080");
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
 *  TODO ৩ → @Entity ক্লাসে, @Id id-র উপরে
 *  TODO ৪ → public interface BookRepository extends JpaRepository<Book, Long>   (@Repository লাগে না)
 *  TODO ৫ → save(book) · findById(id) দেয় Optional → .orElse(null) বা isPresent()/get() · findAll()
 *  TODO ৬ → update: findById → isEmpty() হলে null → get() করা book-এ setTitle/setAuthor/setPrice → save
 *           delete: existsById(id) false হলে false → deleteById(id) → true
 *  TODO ৭ → @GetMapping("/get/{id}") + @PathVariable Long id;  @PutMapping("/update/{id}") + @PathVariable
 *           + @RequestBody;  @DeleteMapping("/delete/{id}") + @PathVariable
 *
 * ধাপ ১:  শুরুতে:  drop table if exists book ... / create table book (price integer not null,
 *                  id bigint not null, author varchar(255), title varchar(255), primary key (id))
 *         POST create    → 201   SQL: select ... where id=?   তারপর  insert into book ...
 *         GET get/1      → 200   SQL: select ... where id=?
 *         PUT update/1   → 200 (price 550, নতুন title)   SQL: select ... তারপর update book set ...
 *         DELETE delete/1→ 200 "Book deleted"   SQL: select count(*) ... তারপর select ... তারপর delete
 *         GET get/1      → 404 (body ফাঁকা)     GET getAll → 404 (list খালি, আমাদের code 404 দিচ্ছে)
 *   - table আমরা লিখিনি — Hibernate Entity দেখে বানিয়েছে (ORM)।
 *   - INSERT-এর আগে SELECT: id আমরা দিয়েছি, তাই save() আগে দেখে নেয় এই id-র row আছে কি না —
 *     থাকলে UPDATE, না থাকলে INSERT। এজন্যই update-এর আলাদা method নেই, save()-ই দুটো কাজ করে।
 *
 * ধাপ ২:  দ্বিতীয় POST-ও 201, কোনো error নেই! body-তে নতুন title/price। getAll-এ মাত্র ১টা book।
 *         SQL: select ... তারপর update (insert না)।
 *   - "create" endpoint চুপচাপ পুরনো book-কে overwrite করল — কারণ client id পাঠাচ্ছে।
 *     সমাধান: id DB নিজে বানাবে (@GeneratedValue) — Lecture 13।
 *
 * ধাপ ৩:  অ্যাপ চালু হয়, কিন্তু POST → 500 Internal Server Error
 *         console: Table "BOOK" not found (this database is empty)
 *   - none = Hibernate table-এ হাতই দেয় না। MySQL-এ আগে থেকে table থাকলে চলত; এখানে নতুন DB,
 *     তাই table নেই। (update = না থাকলে বানাও/বদলাও, data রাখো — লেকচারে MySQL-এ এটাই ছিল।)
 *
 * ধাপ ৪:  /get?id=1  → 404, body-তে Spring-এর error JSON: {"status":404,"error":"Not Found","path":"/api/books/get"}
 *         /get/999   → 404, body ফাঁকা
 *   - প্রথমটায় কোনো endpoint-ই মেলেনি ("/get" path-টাই নেই, আছে "/get/{id}") — Spring নিজে 404 দিল।
 *   - দ্বিতীয়টায় endpoint মিলেছে, method চলেছে, book পায়নি — আমাদের code notFound() দিল।
 *   - ?id=1 ধরতে চাইলে লাগবে @RequestParam (Lecture 13)।
 *
 * বোনাস (শুধু ভাবো): অ্যাপ restart করে getAll করলে আগের book থাকবে? — না, H2 memory-তে ছিল।
 *   MySQL + ddl-auto=update হলে থাকত।
 */
