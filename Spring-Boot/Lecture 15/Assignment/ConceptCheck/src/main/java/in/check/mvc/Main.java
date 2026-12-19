/*
 * Lecture 15 — Concept Check: Spring Boot ছাড়া Spring MVC (DispatcherServlet, HandlerMapping,
 *              argument resolver, HttpMessageConverter, @RestController বনাম @Controller)
 * নোট: spring-boot.html-এ Lecture 15  ·  সময়: ~২০–২৫ মিনিট
 *
 * রেডি: pom (spring-webmvc + tomcat-embed-core + jackson, Boot নেই), Tomcat-এর boilerplate,
 *       Book class, controller method-এর ভেতরটা, আর নিচে send() — Postman-এর কাজটা HttpClient
 *       করে, পাঁচটা request পাঠিয়ে status + body print করে, তারপর program বন্ধ হয়।
 *
 * ── লেখো ──
 *  TODO ১. config/WebConfig — @Configuration, Spring MVC চালু, in.check.mvc scan
 *  TODO ২. controller/BookController — class-এর উপরে: REST controller + base path "/books"
 *  TODO ৩. create() — POST mapping, আর parameter-এ JSON body → Book
 *  TODO ৪. getOne() — GET "/{id}", parameter-এ path variable (নাম "id" লিখে)
 *  TODO ৫. getAll() — GET (base path-ই), parameter-এ query param (নাম "author" লিখে)
 *  TODO ৬. Main — web IoC container বানাও, WebConfig register করো
 *  TODO ৭. Main — DispatcherServlet বানাও (container দিয়ে), Tomcat-এ "dispatcherServlet" নামে add করো
 *          (load-on-startup 1), তারপর "/"-এর সব request ওর কাছে map করো
 *
 * ── চালানো ── (ConceptCheck ফোল্ডার থেকে)
 *  .\mvnw.cmd -q compile exec:exec
 *  (port 8115; Postman লাগবে না। TODO ছাড়া চালালে সব request Tomcat-এর 404 — servlet-ই নেই।)
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. যেমন লিখেছ তেমন রান। পাঁচটা লাইনের status আর body কী? "[bean] BookController created"
 *         আর "Tomcat started on port 8115" — কোনটা আগে print হবে?
 *  ধাপ ২. getOne()-এ @PathVariable("id") থেকে শুধু ("id") মুছে দাও → @PathVariable Long id।
 *         কোন request-গুলোর status বদলাবে, কেন? (লেকচারের ডেমোতেও ঠিক এটা হয়েছিল)
 *  ধাপ ৩. BookController-এ @RestController বদলে @Controller করো (আর কিছু না)। পাঁচটার মধ্যে
 *         কোনগুলো আগের মতোই চলবে, কোনটা ভাঙবে?
 *  ধাপ ৪. WebConfig থেকে শুধু @EnableWebMvc মুছে দাও। controller method কি খুঁজে পাওয়া যাবে?
 *         JSON পড়া/লেখা হবে?
 *  ধাপ ৫. Main-এ .setLoadOnStartup(1) মুছে দাও। প্রথম দুই লাইনের order কী হবে?
 */
package in.check.mvc;

import in.check.mvc.config.WebConfig;
import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    static final int PORT = 8115;
    static final HttpClient client = HttpClient.newHttpClient();

    public static void main(String[] args) throws Exception {
        quietLogs();

        // ── Tomcat boilerplate (রেডি) ──
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(PORT);
        tomcat.getConnector();
        Context context = tomcat.addContext("", new File(".").getAbsolutePath());

        // TODO ৬ — web IoC container বানাও, WebConfig register করো
        AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();
        springContext.register(WebConfig.class);

        // TODO ৭ — DispatcherServlet বানাও, Tomcat-এ add করো, "/"-এ map করো
        DispatcherServlet dispatcherServlet = new DispatcherServlet(springContext);
        Tomcat.addServlet(context, "dispatcherServlet", dispatcherServlet).setLoadOnStartup(1);
        context.addServletMappingDecoded("/", "dispatcherServlet");

        tomcat.start();
        System.out.println("Tomcat started on port " + PORT);

        // ── Postman-এর কাজ এখানে HttpClient করছে ──
        send("POST", "/books", "{\"id\":1,\"title\":\"Clean Code\",\"author\":\"Martin\"}");
        send("POST", "/books", "{\"id\":2,\"title\":\"Refactoring\",\"author\":\"Fowler\"}");
        send("GET", "/books/1", null);
        send("GET", "/books/9", null);
        send("GET", "/books?author=fowler", null);

        System.exit(0);   // কাজ শেষ — server বন্ধ
    }

    // ───────── নিচের সব কিছু রেডি, ছোঁয়ার দরকার নেই ─────────

    static void send(String method, String path, String json) throws Exception {
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create("http://localhost:" + PORT + path));
        if (json == null) {
            b.method(method, HttpRequest.BodyPublishers.noBody());
        } else {
            b.header("Content-Type", "application/json")
             .method(method, HttpRequest.BodyPublishers.ofString(json));
        }
        HttpResponse<String> r = client.send(b.build(), HttpResponse.BodyHandlers.ofString());
        String body = r.body().startsWith("<!doctype") ? "(Tomcat HTML error page)" : r.body();
        System.out.printf("%-6s %-22s -> %d %s%n", method, path, r.statusCode(), body);
    }

    static void quietLogs() {
        Logger.getLogger("").setLevel(Level.WARNING);
        for (var h : Logger.getLogger("").getHandlers()) h.setLevel(Level.WARNING);
        Logger.getLogger("org.apache.catalina").setLevel(Level.SEVERE);   // Tomcat-এর startup কথা বন্ধ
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
 *  TODO ১ → @Configuration  @EnableWebMvc  @ComponentScan(basePackages = "in.check.mvc")
 *  TODO ২ → @RestController  @RequestMapping("/books")
 *  TODO ৩ → method-এর উপরে @PostMapping, parameter-এ @RequestBody
 *  TODO ৪ → @GetMapping("/{id}"), parameter-এ @PathVariable("id")
 *  TODO ৫ → @GetMapping, parameter-এ @RequestParam("author")
 *  TODO ৬ → AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();
 *           springContext.register(WebConfig.class);
 *           (সাধারণ AnnotationConfigApplicationContext দিলে TODO ৭-এর লাইন compile-ই হয় না —
 *            DispatcherServlet চায় WebApplicationContext; লেকচারের ডেমোতে এই error-টাই এসেছিল)
 *  TODO ৭ → new DispatcherServlet(springContext);  Tomcat.addServlet(context, "dispatcherServlet", ds)
 *           .setLoadOnStartup(1);  context.addServletMappingDecoded("/", "dispatcherServlet");
 *
 * ধাপ ১:  [bean] BookController created
 *         Tomcat started on port 8115
 *         POST   /books                 -> 201 {"id":1,"title":"Clean Code","author":"Martin"}
 *         POST   /books                 -> 201 {"id":2,"title":"Refactoring","author":"Fowler"}
 *         GET    /books/1               -> 200 {"id":1,"title":"Clean Code","author":"Martin"}
 *         GET    /books/9               -> 404            (body নেই — notFound().build())
 *         GET    /books?author=fowler   -> 200 [{"id":2,"title":"Refactoring","author":"Fowler"}]
 *   - Tomcat শুধু একটা servlet চেনে — DispatcherServlet। কোন URL-এ কোন method, সেটা HandlerMapping-এর
 *     table থেকে আসে; JSON → Book আর Book → JSON করে Jackson (HttpMessageConverter)।
 *   - bean আগে: load-on-startup 1 থাকায় tomcat.start()-এর ভেতরেই DispatcherServlet-এর init() চলে,
 *     আর init()-ই Spring container refresh করে → controller bean তৈরি।
 *
 * ধাপ ২:  GET /books/1 -> 500,  GET /books/9 -> 500  (POST দুটো আর getAll আগের মতো ঠিক)
 *         console: IllegalArgumentException: Name for argument of type [java.lang.Long] not specified,
 *                  and parameter name information not available via reflection. Ensure that the
 *                  compiler uses the '-parameters' flag.
 *   - compile হওয়া .class-এ parameter-এর নাম ("id") থাকে না, তাই {id}-র সাথে কোনটা মেলাবে argument
 *     resolver জানে না। Spring Boot-এর parent pom নিজে '-parameters' flag দেয়, তাই Boot-এ নাম ছাড়াও
 *     চলে; এখানে Boot নেই → নাম লিখতেই হবে। (@RequestParam("author")-এ নাম আছে বলে getAll বাঁচল।)
 *
 * ধাপ ৩:  POST দুটো 201, GET /books/1 200, /books/9 404 — সব ঠিক!   GET /books?author=fowler -> 500
 *         console: Circular view path [books]: would dispatch back to the current handler URL [/books]
 *                  again. Check your ViewResolver setup!
 *   - @RestController = @Controller + @ResponseBody। ResponseEntity ফেরত দিলে Spring সেটাকে সবসময়
 *     response body ধরে, তাই প্রথম চারটা বাঁচল।
 *   - getAll() সাধারণ List ফেরত দেয়। @ResponseBody ছাড়া Spring ভাবে এটা Model-এর data, আর view-এর
 *     নাম হিসেবে URL থেকে "books" নেয় → "books" view-এ forward → আবার একই /books → circular → 500।
 *     ঠিক করতে: method-এ @ResponseBody, অথবা @RestController ফিরিয়ে আনো।
 *
 * ধাপ ৪:  POST /books -> 415 (দুটোই)    GET /books/1 -> 404    GET /books/9 -> 404
 *         GET /books?author=fowler -> 406
 *         console: Content-Type 'application/json' is not supported  /  No acceptable representation
 *   - mapping কিন্তু খুঁজে পেয়েছে (404-গুলো আমাদের notFound(), "No mapping" না)। @EnableWebMvc ছাড়াও
 *     DispatcherServlet নিজের default HandlerMapping/HandlerAdapter বানিয়ে নেয়।
 *   - কিন্তু JSON converter (Jackson) register হয়নি: JSON body পড়তে পারে না → 415 Unsupported Media
 *     Type; List-কে JSON লিখতে পারে না → 406 Not Acceptable। POST ব্যর্থ, তাই Map ফাঁকা → /books/1-ও 404।
 *     @EnableWebMvc পুরো MVC infrastructure (converter-সহ) ঠিকঠাক সাজায়; Boot-এ এটা auto-config করে।
 *
 * ধাপ ৫:  Tomcat started on port 8115
 *         [bean] BookController created        ← এবার পরে! বাকি পাঁচটা লাইন ধাপ ১-এর মতোই।
 *   - load-on-startup না দিলে Tomcat servlet-কে প্রথম request আসা পর্যন্ত init করে না। প্রথম POST
 *     আসতেই DispatcherServlet.init() → Spring container তৈরি → তারপর request handle। তাই প্রথম
 *     request একটু ধীর। লেকচারের SpringMVCDemo-তে এটা ছিল না; JSPDemo-তে setLoadOnStartup(1) ছিল।
 */
