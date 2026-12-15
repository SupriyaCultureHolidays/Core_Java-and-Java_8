# Lecture 15 — Concept Check: Spring Boot ছাড়া Spring MVC

**সময়:** ~২০–২৫ মিনিট · **নোট:** `DsaTracker/public/spring-boot.html`-এ Lecture 15

লেকচারের `SpringMVCDemo`-র মতো ছোট project: Spring Boot নেই — `spring-webmvc` + embedded Tomcat + Jackson হাতে জোড়া। Tomcat-এর boilerplate, `Book` class, method-এর ভেতরটা আর request পাঠানোর code রেডি; শুধু concept-এর লাইনগুলো (`// TODO ১–৭`) তুমি লিখবে।

## কোথায় কী

| ফাইল | কী লিখবে |
|---|---|
| `config/WebConfig.java` | TODO ১ — `@Configuration`, Spring MVC চালু, package scan |
| `controller/BookController.java` | TODO ২–৫ — controller, mapping, `@RequestBody` / `@PathVariable` / `@RequestParam` |
| `Main.java` | TODO ৬–৭ — web IoC container, `DispatcherServlet` বানিয়ে Tomcat-এ register ও `/`-এ map |

পুরো নির্দেশনা, ৫টা predict-ধাপ আর উত্তর `Main.java`-র উপরে ও নিচে আছে।

## চালানো

ConceptCheck ফোল্ডার থেকে PowerShell-এ:

```powershell
.\mvnw.cmd -q compile exec:exec
```

Program port `8115`-এ Tomcat চালু করে, নিজেই পাঁচটা request পাঠায় (Postman লাগবে না), প্রতিটার status + body print করে বন্ধ হয়ে যায়। TODO লেখার আগে চালালে পাঁচটাই `404 (Tomcat HTML error page)` — কারণ তখনো কোনো servlet register হয়নি।

> Error-এর ধাপে console-এ Tomcat-এর লম্বা `SEVERE` stack trace আসবে — শুধু প্রথম লাইনটা (exception-এর message) পড়লেই যথেষ্ট।
