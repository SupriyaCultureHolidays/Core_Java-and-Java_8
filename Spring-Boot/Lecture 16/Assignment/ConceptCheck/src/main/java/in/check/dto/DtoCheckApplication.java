/*
 * Lecture 16 — Concept Check: DTO (Request/Response), Manual Mapping, Validation ও @Valid
 * নোট: spring-boot.html-এ Lecture 16-এর সেকশনগুলো  ·  সময়: ~২০–২৫ মিনিট
 *
 * রেডি: Student (ভেতরের "entity" — DB নেই, data memory-র Map-এ), দুটো DTO-র field + getter/setter,
 *       StudentService-এর Map/id counter/print লাইন, controller-এর GET দুটো, requests/*.json।
 *       pom.xml-এ spring-boot-starter-validation আগেই দেওয়া আছে। অ্যাপ চলে port 8116-এ।
 *
 * ── লেখো ──
 *  TODO ১. এই ক্লাসে — Boot-এর main annotation
 *  TODO ২. main()-এ — Boot অ্যাপ চালু করো, ফেরত আসা context একটা variable-এ রাখো
 *  TODO ৩. dto/CreateStudentRequestDto — field-এর উপর validation rule, প্রত্যেকটায় নিজের message:
 *          name: ফাঁকা/শুধু space চলবে না + ২ থেকে ৫০ অক্ষর;  email: ফাঁকা চলবে না + সঠিক format;
 *          age: দিতেই হবে + কমপক্ষে ১৮
 *  TODO ৪. service/StudentService.mapToEntity — Request DTO -> Student।
 *          client-এর ৩টে field কপি করো; role ("STUDENT"), deleted (false), createdAt (এখন) — server নিজে বসাবে
 *  TODO ৫. service/StudentService.mapToDto — Student -> Response DTO (id, name, email, age +
 *          message "Student saved successfully")। role/deleted/createdAt বাইরে যাবে না।
 *  TODO ৬. controller/StudentController.createStudent — parameter-এ দুটো annotation:
 *          JSON -> object বানাও, আর তার উপর TODO ৩-এর rule চালাও
 *
 * ── Request পাঠানো ── (Postman, বা ConceptCheck ফোল্ডার থেকে PowerShell-এ curl.exe)
 *  curl.exe -i -X POST http://localhost:8116/api/students -H "Content-Type: application/json" -d "@requests/good.json"
 *  curl.exe -i -X POST http://localhost:8116/api/students -H "Content-Type: application/json" -d "@requests/bad.json"
 *  curl.exe -i -X POST http://localhost:8116/api/students -H "Content-Type: application/json" -d "@requests/sneaky.json"
 *  curl.exe -i -X POST http://localhost:8116/api/students -H "Content-Type: application/json" -d "@requests/spaces.json"
 *  curl.exe -i http://localhost:8116/api/students
 *  curl.exe -i http://localhost:8116/api/students/2
 *  (প্রতিটা ধাপের আগে অ্যাপ restart করো — Map খালি হয়ে id আবার 1 থেকে শুরু হবে)
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. good.json POST — status কত? response-এ কোন কোন key থাকবে (role/deleted থাকবে?)
 *         তারপর bad.json POST — status? console-এ "service: createStudent called" ছাপা হবে?
 *         response body-তে তোমার লেখা message-গুলো দেখা যাবে? না গেলে কোথায় দেখা যাবে?
 *  ধাপ ২. ধাপ ১-এর পরে (restart না করে) sneaky.json POST — ওতে "id": 999, "role": "ADMIN",
 *         "deleted": true আছে। response-এ id কত? console-এর "saved: ..." লাইনে role আর deleted কী?
 *  ধাপ ৩. controller থেকে শুধু @Valid মুছে দাও (rule-গুলো DTO-তে থেকেই যাবে)। bad.json POST করো।
 *         status? data কি save হলো?
 *  ধাপ ৪. name-এর উপর @NotBlank বদলে @NotNull করো (message একই রাখো)। spaces.json POST করো
 *         (name = "   ")। কী হবে? @Size(min = 2) কি আটকাবে?
 *  ধাপ ৫. application.properties-এর শেষ লাইনের # সরাও, restart করে bad.json POST করো।
 *         response body-তে এবার নতুন কী এলো? এটা কি frontend-এর জন্য সুন্দর?
 */
package in.check.dto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// TODO ১
@SpringBootApplication
public class DtoCheckApplication {

    public static void main(String[] args) {
        // TODO ২
        // ConfigurableApplicationContext context = SpringApplication.run(DtoCheckApplication.class, args);
        ConfigurableApplicationContext context = SpringApplication.run(DtoCheckApplication.class, args);
        System.out.println("Context : " + context);

        System.out.println("Student API ready on http://localhost:8116");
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
 *  TODO ১/২ → @SpringBootApplication;  ConfigurableApplicationContext context = SpringApplication.run(DtoCheckApplication.class, args);
 *  TODO ৩ → name: @NotBlank(message = ...) + @Size(min = 2, max = 50, message = ...)
 *           email: @NotBlank + @Email      age: @NotNull + @Min(value = 18, message = ...)
 *           (age Integer — primitive int হলে null-ই হতে পারত না, @NotNull অর্থহীন হতো)
 *  TODO ৪ → new Student() → setName/setEmail/setAge(requestDto.getX()) → setRole("STUDENT"),
 *           setDeleted(false), setCreatedAt(LocalDateTime.now()) → return
 *  TODO ৫ → new StudentResponseDto() → setId/setName/setEmail/setAge(student.getX()) → setMessage(...) → return
 *  TODO ৬ → @Valid @RequestBody CreateStudentRequestDto requestDto
 *
 * ধাপ ১:  good.json → 201
 *           {"age":21,"email":"amit@gmail.com","id":1,"message":"Student saved successfully","name":"Amit"}
 *         console: service: createStudent called
 *                  saved: Student{id=1, name='Amit', email='amit@gmail.com', age=21, role=STUDENT, deleted=false}
 *   - response-এ role/deleted/createdAt নেই — Response DTO-তে যা রেখেছি, শুধু সেটাই বাইরে যায়।
 *         bad.json → 400  {"timestamp":"...","status":400,"error":"Bad Request","path":"/api/students"}
 *         "service: createStudent called" ছাপা হয়নি — validation fail করলে method-ই চলে না।
 *         তোমার message-গুলো body-তে নেই; আছে console-এর WARN লাইনে:
 *           Resolved [...MethodArgumentNotValidException: Validation failed for argument [0] ... with 4 errors:
 *           ... default message [Name is required] ... [Name must be 2 to 50 characters]
 *           ... [Email must be valid] ... [Age must be at least 18]
 *   - ৪টে error: name ফাঁকা হওয়ায় @NotBlank আর @Size দুটোই fail করেছে। সব rule একসাথে চেক হয়,
 *     প্রথম ভুলে থেমে যায় না।
 *
 * ধাপ ২:  sneaky.json → 201, response-এ "id":2 (999 না)
 *         console: saved: Student{id=2, name='Neha', ..., role=STUDENT, deleted=false}
 *   - Request DTO-তে id/role/deleted field-ই নেই, তাই JSON-এর বাড়তি key Jackson চুপচাপ ফেলে দিল।
 *     (bad.json fail করায় service চলেনি, তাই id 2 — 3 না।)
 *   - Controller সরাসরি Student নিলে client নিজেকে ADMIN বানাতে পারত = mass assignment।
 *
 * ধাপ ৩:  bad.json → 201  {"age":15,"email":"wrong-email","id":1,...,"name":""}
 *         console: saved: Student{id=1, name='', email='wrong-email', age=15, ...}
 *   - annotation-গুলো শুধু rule লিখে রাখে; @Valid না থাকলে কেউ সেগুলো চালায় না → ভুল data সোজা save।
 *
 * ধাপ ৪:  spaces.json → 201, "name":"   " save হয়ে গেল
 *   - @NotNull শুধু null আটকায়; "   " null না। @Size(min = 2)-ও পাস — ৩টে space = ৩ অক্ষর।
 *     String-এ তাই @NotBlank (null, "", শুধু space — তিনটেই আটকায়)।
 *
 * ধাপ ৫:  400, body-তে এবার "errors":[ {...,"field":"age","rejectedValue":15,"codes":[...],
 *         "defaultMessage":"Age must be at least 18"}, ... ] — প্রতি error-এ codes/arguments/objectName সহ
 *         অনেক ভেতরের তথ্য।
 *   - message এখন client পায়, কিন্তু format জটিল ও Spring-এর ভেতরের জিনিসে ভরা। পরের লেকচারে
 *     @RestControllerAdvice + @ExceptionHandler(MethodArgumentNotValidException.class) দিয়ে
 *     {"name": "Name is required", ...}-এর মতো পরিষ্কার নিজের format বানানো হবে।
 */
