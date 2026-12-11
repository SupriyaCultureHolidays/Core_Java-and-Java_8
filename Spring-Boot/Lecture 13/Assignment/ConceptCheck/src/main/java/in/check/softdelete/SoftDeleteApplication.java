/*
 * Lecture 13 — Concept Check: Soft Delete, Derived Query Method, @RequestParam, @GeneratedValue
 * নোট: spring-boot.html sec-99 থেকে sec-106  ·  সময়: ~২৫ মিনিট
 *
 * রেডি: Lecture 12-এর পুরো CRUD (create/get/getAll/update/delete) চালু অবস্থায় আছে, Book-এ
 *       deleted field + getter/setter, softDeleteBook-এর controller method-এর ভেতরটা, requests/*.json।
 *       requests/-এ এখন "id" নেই — id DB বানাবে।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main annotation
 *  TODO ২. main()-এ — Boot অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো
 *  TODO ৩. entity/Book — id DB নিজে বানাবে (auto increment)
 *  TODO ৪. repository/BookRepository — দুটো method শুধু নাম দিয়ে: যেসব book মোছা হয়নি (List),
 *          আর id মেলে এবং মোছা হয়নি (Optional)। কোনো query/implementation লিখবে না।
 *  TODO ৫. service/BookService — create-এ deleted সবসময় false; get/getAll/update-এ findById/findAll-এর
 *          বদলে TODO ৪-এর method
 *  TODO ৬. service/BookService — softDeleteBook: খোঁজো → deleted = true → save
 *  TODO ৭. controller/BookController — get/update/delete-এ id এখন path থেকে না, query থেকে আসবে
 *          (/get?id=1); আর softDeleteBook হবে PATCH /api/books/delete-soft?id=1
 *
 * ── Request পাঠানো ── (Postman, বা ConceptCheck ফোল্ডার থেকে PowerShell-এ curl.exe)
 *  curl.exe -i -X POST http://localhost:8080/api/books/create -H "Content-Type: application/json" -d "@requests/book-a.json"
 *  curl.exe -i -X POST http://localhost:8080/api/books/create -H "Content-Type: application/json" -d "@requests/book-b.json"
 *  curl.exe -i -X PATCH "http://localhost:8080/api/books/delete-soft?id=1"
 *  curl.exe -i http://localhost:8080/api/books/getAll
 *  curl.exe -i "http://localhost:8080/api/books/get?id=1"
 *  (PowerShell-এ ?-ওয়ালা URL উদ্ধৃতি চিহ্নের ভেতরে রাখো)
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. book-a আর book-b POST করো — id কত আসবে? তারপর id 1-কে soft delete, তারপর getAll,
 *         get?id=1, আর আবার একই soft delete। প্রতিটার status? soft delete-এ console-এ DELETE SQL আসবে?
 *  ধাপ ২. create-এ setDeleted(false) লাইনটা comment করো। অ্যাপ restart করে শুধু book-sneaky.json
 *         POST করো (ওতে "deleted": true আছে), তারপর getAll আর get?id=1। কী হবে, আর বিপদটা কী?
 *  ধাপ ৩. BookRepository-তে আরেকটা লাইন যোগ করো:  List<Book> findAllAndDeletedFalse();
 *         (কোথাও ব্যবহার করবে না) — অ্যাপ start হবে?
 *  ধাপ ৪. একটা book POST করে পাঠাও:  /get/1  আর  /get  (id ছাড়া)। দুটোর status কত, কেন?
 *  ধাপ ৫. Book-এ TODO ৩-এর annotation comment করো, book-a POST করো। কী হবে?
 */
package in.check.softdelete;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
public class SoftDeleteApplication {

    public static void main(String[] args) {
        // TODO ২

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
 *  TODO ৩ → id-র উপরে @GeneratedValue(strategy = GenerationType.IDENTITY)
 *  TODO ৪ → List<Book> findByDeletedFalse();    Optional<Book> findByIdAndDeletedFalse(Long id);
 *           (findBy + field-এর নাম + শর্ত; "DeletedIsFalse" লিখলেও একই)
 *  TODO ৫ → save-এর আগে book.setDeleted(false); findById → findByIdAndDeletedFalse; findAll → findByDeletedFalse
 *  TODO ৬ → findByIdAndDeletedFalse → isEmpty() হলে false → get() করা book-এ setDeleted(true) → save → true
 *  TODO ৭ → @GetMapping("/get") + @RequestParam Long id (update/delete-ও একইভাবে);
 *           softDeleteBook-এর উপরে @PatchMapping("/delete-soft"), parameter-এ @RequestParam
 *
 * ধাপ ১:  POST book-a → 201 {"author":"Robert Martin","deleted":false,"id":1,...}   book-b → 201, id 2
 *         PATCH delete-soft?id=1 → 200 "Book soft-deleted"
 *           SQL: select ... where b1_0.id=? and b1_0.deleted=false   ← derived method-এর query
 *                ...  update book set author=?,deleted=?,price=?,title=? where id=?   ← DELETE না, UPDATE
 *         getAll → 200, শুধু id 2      get?id=1 → 404      আবার PATCH id 1 → 404
 *   - row DB-তে রয়ে গেছে, শুধু deleted=true। তাই সব read-এ "deleted=false" শর্ত লাগল —
 *     findById/findAll রেখে দিলে মোছা book-ও দেখা যেত।
 *   - id আমরা পাঠাইনি — IDENTITY দিয়ে DB 1, 2 বানিয়েছে।
 *
 * ধাপ ২:  POST → 201 কিন্তু body-তে "deleted":true !   getAll → 404,  get?id=1 → 404
 *   - client body-তে deleted পাঠিয়ে নিজেই book লুকিয়ে ফেলল — নতুন book জন্ম থেকেই "মোছা"।
 *     তাই create/update-এ server নিজে deleted=false বসায়; deleted=true হওয়ার একমাত্র রাস্তা
 *     soft-delete endpoint।
 *
 * ধাপ ৩:  অ্যাপ start-ই হয় না:  No property 'findAll' found for type 'Book'
 *   - Spring Data method-এর নাম ভেঙে query বানায়, আর সেটা startup-এই যাচাই করে। "findBy"-এর পরে
 *     Entity-র field-এর নাম আসতে হবে; "findAllAnd..." পড়ে সে "findAll" নামের field খুঁজেছে। এখানে
 *     typo মানে runtime bug না, শুরুতেই fail (ভালো জিনিস)।
 *
 * ধাপ ৪:  /get/1 → 404 (Spring-এর error JSON, path "/api/books/get/1")     /get → 400 Bad Request
 *   - endpoint এখন "/get" আর id আসে ?id= থেকে, তাই "/get/1" path-টাই নেই।
 *   - @RequestParam ডিফল্টে required — id না দিলে method চলেই না, 400।
 *     (@PathVariable = URL-এর অংশ /get/1;  @RequestParam = ?-এর পরে /get?id=1)
 *
 * ধাপ ৫:  POST → 500 Internal Server Error
 *         console: Identifier of entity 'in.check.softdelete.entity.Book' must be manually assigned
 *                  before calling 'persist()'
 *   - @Id আছে কিন্তু কে মান দেবে বলা নেই, আর request-এও id নেই → Hibernate save করতে পারে না।
 *     Lecture 12-এর ধাপ ২-এর মতো client id দিলে আবার চুপচাপ overwrite-এর বিপদ। তাই @GeneratedValue।
 */
