/*
 * Lecture 14 — Concept Check: Servlet, Tomcat, Lifecycle, getParameter, Status Code
 * নোট: spring-boot.html sec-107 থেকে sec-116  ·  সময়: ~২৫ মিনিট
 *
 * লেকচারে: Tomcat আলাদা install → mvn package → crud-app.war → webapps-এ deploy → /crud-app/hello।
 * এখানে:   Tomcat একটা library (embedded) — এই Main নিজেই Tomcat চালু করে, আর compiled ক্লাসগুলোকে
 *          WAR-এর WEB-INF/classes হিসেবে দেখায়। Tomcat সেখানে @WebServlet খুঁজে নিজেই Servlet
 *          register করে — ঠিক external Tomcat-এর মতো। পার্থক্য শুধু: context path "" (তাই /hello),
 *          আর install/deploy লাগে না। (Spring Boot-ও ভেতরে এভাবেই embedded Tomcat চালায়।)
 *          এই Main ফাইলটা রেডি — এখানে কিছু লিখতে হবে না।
 *
 * রেডি: Main (Tomcat চালু/বন্ধ), HelloServlet-এর constructor + countRequest(),
 *       UserServlet-এর Map, doPost/doGet-এর কাঠামো আর writeJson() helper।
 *
 * ── লেখো ──
 *  TODO ১. HelloServlet — class লাইনে: "/hello" mapping আর Servlet হওয়া (কোন ক্লাস extend করবে?)
 *  TODO ২. HelloServlet — একবারের setup method
 *  TODO ৩. HelloServlet — GET handler: name parameter, status, content type, body
 *  TODO ৪. HelloServlet — বন্ধের সময়ের cleanup method
 *  TODO ৫. UserServlet — class লাইনে: "/users" mapping আর Servlet হওয়া
 *  TODO ৬. UserServlet — doPost-এ id আর name, doGet-এ id: request থেকে পড়ো
 *  TODO ৭. UserServlet — doPost: কিছু missing হলে 400 আর থামো
 *  TODO ৮. UserServlet — doGet: user না পেলে 404 আর থামো
 *
 * ── চালানো ── (ConceptCheck ফোল্ডার থেকে PowerShell-এ)
 *  .\mvnw.cmd -q compile exec:java          ← compile করে server চালু; বন্ধ করতে এই terminal-এ Enter
 *  (8080 ব্যস্ত থাকলে:  .\mvnw.cmd -q compile exec:java "-Dexec.args=8081"  আর URL-এ 8081)
 *  code বদলালে: Enter চেপে বন্ধ করো → আবার একই command।
 *
 * ── Request পাঠানো ── (আরেকটা terminal-এ; ?/&-ওয়ালা URL উদ্ধৃতি চিহ্নের ভেতরে)
 *  curl.exe -i "http://localhost:8080/hello"
 *  curl.exe -i "http://localhost:8080/hello?name=Rahim"
 *  curl.exe -i -X POST "http://localhost:8080/users?id=1&name=Rahim"
 *  curl.exe -i "http://localhost:8080/users?id=1"
 *
 * ── তারপর: আগে predict → রান → মেলাও (প্রতিটা ধাপ শেষে বদল ফিরিয়ে দাও) ──
 *  ধাপ ১. server চালু করো। কোনো request-এর আগে console-এ কী কী আসবে? তারপর /hello আর
 *         /hello?name=Rahim পাঠাও — constructor/init কতবার? doGet-এর # কত পর্যন্ত? response-এর
 *         Content-Type কী? শেষে Enter চাপো — কী print হবে?
 *  ধাপ ২. HelloServlet-এর mapping বদলাও:  @WebServlet(value = "/hello", loadOnStartup = 1)
 *         server চালু করো, কোনো request পাঠাবে না — console-এ এবার কী, কোন ক্রমে?
 *  ধাপ ৩. পরপর পাঠাও, প্রতিটার status predict করো:
 *           POST /users?id=1&name=Rahim     POST /users?name=Karim     POST /users?id=abc&name=Karim
 *           GET  /users?id=1                GET  /users?id=99          GET  /users
 *  ধাপ ৪. UserServlet-এর doGet-এ TODO ৮-এর "থামো" লাইনটা (return) comment করো। restart করে
 *         GET /users?id=99 — status আর body কী আসবে? (লেকচারের UserServlet-এ ঠিক এই বাগটা ছিল)
 *  ধাপ ৫. server restart করে (আগে /hello-তে কিছু পাঠাবে না) পাঠাও:
 *           curl.exe -i -X PUT "http://localhost:8080/users?id=1&name=Karim"
 *           curl.exe -i -X DELETE "http://localhost:8080/hello"
 *           curl.exe -i "http://localhost:8080/hello/"
 *         তিনটার status? DELETE-এর পরে console-এ কিছু আসবে?
 */
package in.check.servlet;

import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.catalina.Context;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;
import org.apache.tomcat.util.scan.StandardJarScanner;

public class Main {

    // Tomcat-এর INFO/WARNING log বন্ধ — শুধু আমাদের println আর আসল error দেখা যাবে
    private static final Logger TOMCAT_LOG = Logger.getLogger("org.apache");

    public static void main(String[] args) throws Exception {
        TOMCAT_LOG.setLevel(Level.SEVERE);           // শুধু আসল error দেখাবে
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8080;

        // ── এই অংশটা "Tomcat install করে WAR deploy করা"-র বদলি — মুখস্থ করার দরকার নেই ──
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(port);
        tomcat.setBaseDir(new File("target/tomcat").getAbsolutePath());
        tomcat.getConnector();                       // port-এ HTTP শোনার connector
        tomcat.setAddDefaultWebXmlToWebapp(false);   // JSP/default servlet লাগবে না

        File docBase = new File("target/webapp");
        docBase.mkdirs();
        Context ctx = tomcat.addWebapp("", docBase.getAbsolutePath());   // context path "" → /hello, /users
        ((StandardJarScanner) ctx.getJarScanner()).setScanClassPath(false);
        ctx.setParentClassLoader(Main.class.getClassLoader());   // mvnw exec:java-তেও Servlet API খুঁজে পাবে

        // compiled ক্লাসগুলোকে WAR-এর WEB-INF/classes হিসেবে দেখাও —
        // Tomcat সেখানে @WebServlet খুঁজে নিজেই Servlet register করবে (লেকচারের মতোই)
        WebResourceRoot resources = new StandardRoot(ctx);
        resources.addPreResources(new DirResourceSet(resources, "/WEB-INF/classes",
                new File("target/classes").getAbsolutePath(), "/"));
        ctx.setResources(resources);

        tomcat.start();
        System.out.println("Tomcat started on http://localhost:" + port + "  (press Enter to stop)");

        if (System.in.read() == -1) {                // Enter চাপা পর্যন্ত server চলবে
            tomcat.getServer().await();              // (console না থাকলে চিরকাল চলবে)
        }

        System.out.println("Stopping Tomcat...");
        tomcat.stop();
        tomcat.destroy();
        System.out.println("Tomcat stopped");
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
 *  TODO ১ → ক্লাসের উপরে @WebServlet("/hello"), আর  public class HelloServlet extends HttpServlet
 *  TODO ২ → @Override public void init() { ... }
 *  TODO ৩ → @Override protected void doGet(HttpServletRequest request, HttpServletResponse response)
 *           throws IOException { ... }   ভেতরে request.getParameter("name"), response.setStatus(200),
 *           response.setContentType("text/plain"), response.getWriter().write(...)
 *  TODO ৪ → @Override public void destroy() { ... }
 *  TODO ৫ → @WebServlet("/users") + extends HttpServlet
 *  TODO ৬ → request.getParameter("id"), request.getParameter("name")  — দুটোই String (বা null)
 *  TODO ৭ → if (idParam == null || name == null) { writeJson(response, 400, "..."); return; }
 *           — parseInt-এর আগেই, নইলে null parse করতে গিয়ে exception
 *  TODO ৮ → if (name == null) { writeJson(response, 404, "..."); return; }
 *
 * ধাপ ১:  চালু হতেই শুধু:  Tomcat started on http://localhost:8080  (press Enter to stop)
 *         প্রথম /hello-তে:  [Hello] constructor
 *                          [Hello] init()
 *                          [Hello] doGet() #1          body: Hello Guest
 *         দ্বিতীয়টায় শুধু:   [Hello] doGet() #2          body: Hello Rahim
 *         Content-Type: text/plain;charset=ISO-8859-1   (charset না দিলে Tomcat নিজে এটা বসায়)
 *         Enter → Stopping Tomcat...  [Hello] destroy()  Tomcat stopped
 *   - object বানানো আর init() হয় একবারই, প্রথম request-এ (lazy); প্রতি request-এ শুধু doGet।
 *   - #2 মানে একই object — instance field সব request share করে। তাই request-এর data (id, name)
 *     কখনো Servlet-এর field-এ রাখবে না, local variable-এ রাখো।
 *   - destroy() একবার, container বন্ধের সময়। constructor/init/destroy আমরা কেউ ডাকিনি — Tomcat
 *     ডেকেছে (web app-এ Inversion of Control)।
 *
 * ধাপ ২:  request ছাড়াই:  [Hello] constructor
 *                         [Hello] init()
 *                         Tomcat started on http://localhost:8080  (press Enter to stop)
 *   - loadOnStartup = 1 → Tomcat চালু হওয়ার সময়েই Servlet বানিয়ে init করে (eager), "started"-এর
 *     আগেই। প্রথম user-কে init-এর দেরি সইতে হয় না। (Spring-এর DispatcherServlet-ও এভাবে চালু হয়।)
 *
 * ধাপ ৩:  POST id=1&name=Rahim     → 201  {"message":"User added","id":1}
 *         POST name=Karim (id নেই)  → 400  {"message":"id and name are required"}
 *         POST id=abc&name=Karim    → 500  Tomcat-এর HTML error page:
 *                                          java.lang.NumberFormatException: For input string: "abc"
 *                                          (console-এ SEVERE: Servlet.service() ... threw exception)
 *         GET ?id=1  → 200 {"id":1,"name":"Rahim"}     GET ?id=99 → 404 {"message":"User not found"}
 *         GET (id ছাড়া) → 200 {"count":1}
 *   - getParameter() সবসময় String দেয়, না থাকলে null। null চেক করেছি তাই 400; কিন্তু "abc" null না,
 *     parseInt ফেটে গেল → ধরা না-পড়া exception → Tomcat 500 দেয়। দোষ client-এর, তাই ঠিক উত্তর
 *     400 — parseInt-কে try/catch (NumberFormatException)-এ রেখে 400 পাঠাতে হয় (নোটের সেকশন ১১১)।
 *
 * ধাপ ৪:  GET /users?id=99 → 200 (!)
 *         body:  {"message":"User not found"}{"id":99,"name":"null"}
 *   - setStatus(404) হলো, body লেখা হলো — কিন্তু method থামল না। নিচে আবার setStatus(200) পুরনোটা
 *     মুছে দিল, আর দ্বিতীয় JSON আগেরটার পেছনে জুড়ে গেল। response client-এ যায় method শেষ হলে,
 *     তাই শেষ status-টাই জেতে। লেকচারের code-এ 404-এর পরে userToJson(null) চলত → NullPointerException
 *     → 500। নিয়ম: error response লেখার পরে সঙ্গে সঙ্গে return।
 *
 * ধাপ ৫:  PUT /users      → 405  "HTTP method PUT is not supported by this URL"
 *         DELETE /hello   → 405  "HTTP method DELETE is not supported by this URL"
 *         GET /hello/     → 404  (Tomcat-এর HTML page)
 *         DELETE-এর পরে console:  [Hello] constructor   [Hello] init()   (doGet # আসে না)
 *   - service() HTTP method দেখে doGet/doPost/doPut/doDelete ডাকে। doPut override করিনি →
 *     HttpServlet-এর নিজের doPut চলে, সে 405 পাঠায়। (লেকচারের ফাঁকা doPut-ও তাই কাজ করে না।)
 *   - DELETE /hello request তো /hello Servlet-এ পৌঁছেছে — তাই তার প্রথম request হিসেবে object +
 *     init হলো, তারপর service() দেখল doDelete নেই → 405।
 *   - mapping হুবহু মেলে: "/hello/" আর "/hello" আলাদা path, কোনো Servlet নেই → 404।
 */
