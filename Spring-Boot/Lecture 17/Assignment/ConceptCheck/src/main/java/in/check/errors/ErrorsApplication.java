/*
 * Lecture 17 — Concept Check: Custom Exception, @RestControllerAdvice, @ExceptionHandler, Error Response
 * নোট: spring-boot.html-এ Lecture 17-এর সেকশনগুলো  ·  সময়: ~২৫ মিনিট
 *
 * রেডি: pom (webmvc + validation), in-memory StudentService (id 1 = Riya আগে থেকেই আছে),
 *       Controller-এর GET/POST, request DTO-র validation annotation, ErrorResponse record,
 *       handler method-গুলোর ভেতরের বেশিরভাগ লাইন, requests/*.json।
 *       DB নেই — লেকচারের MySQL/JPA বাদ, যাতে মনোযোগ শুধু exception → HTTP response-এ থাকে।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main annotation; main()-এ অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো
 *  TODO ২. exception/StudentNotFoundException — constructor-এর message parent class-কে দাও
 *  TODO ৩. StudentService.getStudent — student না পেলে null না, StudentNotFoundException ছোঁড়ো
 *          (Optional + orElseThrow; তারপর placeholder return লাইনটা মুছে দাও)
 *  TODO ৪. exception/GlobalExceptionHandler — ক্লাসটাকে সব controller-এর "error desk" বানাও (একটা annotation)
 *  TODO ৫. handleNotFound — কোন exception ধরবে (annotation), আর path-এ request-এর URL বসাও
 *  TODO ৬. handleValidation — কোন exception ধরবে (annotation), আর প্রতিটা field error map-এ ভরো
 *  TODO ৭. handleAnything — বাকি সব অজানা exception-এর জন্য safety net (annotation)
 *  TODO ৮. StudentController.create — request body-র validation চালু করো
 *
 * ── Request পাঠানো ── (Postman, বা ConceptCheck ফোল্ডার থেকে PowerShell-এ curl.exe; requests/students.http-ও আছে)
 *  curl.exe -i http://localhost:8080/api/students/1
 *  curl.exe -i http://localhost:8080/api/students/99
 *  curl.exe -i http://localhost:8080/api/students/abc
 *  curl.exe -i -X POST http://localhost:8080/api/students -H "Content-Type: application/json" -d "@requests/valid.json"
 *  curl.exe -i -X POST http://localhost:8080/api/students -H "Content-Type: application/json" -d "@requests/invalid.json"
 *  curl.exe -i -X POST http://localhost:8080/api/students -H "Content-Type: application/json" -d "@requests/age-text.json"
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. সব TODO লিখে অ্যাপ চালাও। /1, /99, valid.json POST, invalid.json POST — প্রতিটার status আর body কী?
 *  ধাপ ২. GlobalExceptionHandler-এর উপরের TODO ৪-এর annotation comment করো। আবার /99 আর invalid.json।
 *         status কত? body-র আকার কি এখনো আমাদের ErrorResponse?
 *  ধাপ ৩. annotation ফিরিয়ে দাও। এবার create-এর TODO ৮ (validation চালু করার annotation) সরাও, invalid.json POST করো।
 *  ধাপ ৪. সব ঠিক অবস্থায় /abc আর age-text.json পাঠাও — দুটোই client-এর ভুল, তাহলে 400 আসবে তো?
 *         তারপর TODO ৭-এর annotation comment করো, আবার পাঠাও।
 *  ধাপ ৫. StudentNotFoundException-এ  extends RuntimeException  বদলে  extends Exception  করো। অ্যাপ compile হবে?
 */
package in.check.errors;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
@SpringBootApplication
public class ErrorsApplication {

    public static void main(String[] args) {
        // TODO ১
        ConfigurableApplicationContext context = SpringApplication.run(ErrorsApplication.class, args);
        System.out.println("Context : " + context);

        System.out.println("Student API ready on http://localhost:8080");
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
 *  TODO ১ → @SpringBootApplication;  ConfigurableApplicationContext context = SpringApplication.run(ErrorsApplication.class, args);
 *  TODO ২ → super(message);   (না লিখলে ধাপ ১-এ /99-এর body-তে "message":null আসে — getMessage() parent-এর কাছ থেকে আসে)
 *  TODO ৩ → return Optional.ofNullable(store.get(id))
 *                   .orElseThrow(() -> new StudentNotFoundException("Student with id " + id + " not found"));
 *  TODO ৪ → @RestControllerAdvice   (= @ControllerAdvice + @ResponseBody, তাই return করা object JSON হয়)
 *  TODO ৫ → @ExceptionHandler(StudentNotFoundException.class);  path-এ request.getRequestURI()
 *  TODO ৬ → @ExceptionHandler(MethodArgumentNotValidException.class);
 *           ex.getBindingResult().getFieldErrors().forEach(e -> fieldErrors.put(e.getField(), e.getDefaultMessage()));
 *  TODO ৭ → @ExceptionHandler(Exception.class)
 *  TODO ৮ → create(@Valid @RequestBody CreateStudentRequest req)
 *
 * ধাপ ১:  /1  → 200 {"id":1,"name":"Riya","age":21,"email":"riya@gmail.com"}
 *         /99 → 404 {"statusCode":404,"error":"Not Found","message":"Student with id 99 not found",
 *                    "path":"/api/students/99","fieldErrors":null}
 *         valid.json   → 201 {"id":2,"name":"Amit","age":22,"email":"amit@gmail.com"}
 *         invalid.json → 400 {"statusCode":400,"error":"Bad Request","message":"Validation failed","path":"/api/students",
 *                    "fieldErrors":{"name":"Name cannot be blank","age":"Student must be at least 18 years old",
 *                                   "email":"Email must be valid"}}     (HashMap — field-এর ক্রম বদলাতে পারে)
 *   - controller-এ একটাও if নেই। service শুধু exception ছোঁড়ে; কোন status আর কোন JSON যাবে,
 *     সেটা এক জায়গায় (GlobalExceptionHandler) ঠিক হয়। সব error-এর আকার একই।
 *
 * ধাপ ২:  /99 → 500 {"timestamp":"...","status":500,"error":"Internal Server Error","path":"/api/students/99"}
 *         console-এ পুরো stack trace: StudentNotFoundException: Student with id 99 not found
 *         invalid.json → 400 {"timestamp":"...","status":400,"error":"Bad Request","path":"/api/students"}
 *   - annotation ছাড়া ক্লাসটা bean-ই না, Spring চেনেই না → handler নেই। exception controller পেরিয়ে
 *     Boot-এর default /error-এ যায়। Boot আমাদের custom exception-এর মানে জানে না → 500 (ভুল! আসলে 404)।
 *   - validation-এ default-ও 400 দেয় (Spring নিজের exception চেনে), কিন্তু কোন field ভুল, সেটা body-তে নেই,
 *     আর message-ও নেই (Boot নিরাপত্তার জন্য লুকায়; spring.web.error.include-message=always দিলে আসে)।
 *
 * ধাপ ৩:  invalid.json → 201 {"id":2,"name":"","age":15,"email":"wrong-email"}   (আগে valid.json পাঠালে id 3)
 *   - DTO-তে @NotBlank/@Min/@Email লেখা থাকলেও @Valid ছাড়া কেউ সেগুলো যাচাই করে না। ভুল data চুপচাপ save।
 *
 * ধাপ ৪:  TODO ৭ থাকা অবস্থায়:
 *           /abc          → 500 {"statusCode":500,...,"message":"Something went wrong. Please try again later.","path":"/api/students/abc",...}
 *           age-text.json → 500 একই message, path "/api/students"
 *         TODO ৭-এর annotation comment করার পরে:
 *           /abc          → 400 {"timestamp":"...","status":400,"error":"Bad Request","path":"/api/students/abc"}
 *           age-text.json → 400 একই আকার; console-এ WARN: MethodArgumentTypeMismatchException / HttpMessageNotReadableException
 *   - "abc"-কে Long বানানো যায় না, "twenty"-কে Integer না — দুটোই client-এর ভুল (400)। Spring নিজে এদের 400 দেয়,
 *     কিন্তু আমাদের @ExceptionHandler(Exception.class) আগে ধরে ফেলে, তাই 500। catch-all handler Spring-এর
 *     নিজের 4xx-গুলোকেও গিলে ফেলে! সমাধান catch-all সরানো না — এই দুটোর জন্য আলাদা specific handler
 *     (MethodArgumentTypeMismatchException, HttpMessageNotReadableException → 400), কারণ সবচেয়ে specific handler জেতে।
 *   - লেকচারের code-এ RuntimeException-এর handler-ও আছে; এই দুটো exception RuntimeException-এর subclass,
 *     তাই সেখানেও এরা 500 হয়ে যেত।
 *
 * ধাপ ৫:  compile হয় না:
 *           StudentService.java (orElseThrow-এর লাইন): unreported exception in.check.errors.exception.StudentNotFoundException;
 *           must be caught or declared to be thrown
 *   - Exception = checked: প্রতিটা method-এ throws লিখতে হতো (service → controller সব জায়গায়)।
 *     RuntimeException = unchecked: কিছু লিখতে হয় না, exception নিজে উপরে উঠে handler পর্যন্ত যায়।
 *     তাই business exception সাধারণত RuntimeException extend করে।
 */
