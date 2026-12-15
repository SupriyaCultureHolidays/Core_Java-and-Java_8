# Lecture 17 — Concept Check: Exception Handling

**সময়:** ~২৫ মিনিট · **নোট:** `DsaTracker/public/spring-boot.html`-এর Lecture 17 অংশ

সব নির্দেশ, TODO তালিকা, ৫টা predict-ধাপ আর একদম নিচে উত্তর আছে
`src/main/java/in/check/errors/ErrorsApplication.java`-এর মাথায়/শেষে। উত্তর রান করার পরে পড়ো।

## চালানো

```powershell
cd "Spring-Boot/Lecture 17/Assignment/ConceptCheck"
.\mvnw.cmd -q clean compile        # TODO ছাড়াও compile হয়
.\mvnw.cmd spring-boot:run         # http://localhost:8080
```

DB লাগে না — data একটা in-memory `Map`-এ (id 1 = Riya আগে থেকেই আছে)। অ্যাপ restart করলে data আবার শুরু থেকে।

## Request

`requests/students.http` (VS Code REST Client / IntelliJ) অথবা PowerShell-এ এই ফোল্ডার থেকে:

```powershell
curl.exe -i http://localhost:8080/api/students/1
curl.exe -i http://localhost:8080/api/students/99
curl.exe -i http://localhost:8080/api/students/abc
curl.exe -i -X POST http://localhost:8080/api/students -H "Content-Type: application/json" -d "@requests/valid.json"
curl.exe -i -X POST http://localhost:8080/api/students -H "Content-Type: application/json" -d "@requests/invalid.json"
curl.exe -i -X POST http://localhost:8080/api/students -H "Content-Type: application/json" -d "@requests/age-text.json"
```

## যা লিখবে (৮টা TODO)

| ফাইল | TODO |
|---|---|
| `ErrorsApplication` | ১ — `@SpringBootApplication` + `SpringApplication.run(...)` |
| `exception/StudentNotFoundException` | ২ — message parent-কে দাও |
| `StudentService` | ৩ — না পেলে custom exception (orElseThrow) |
| `exception/GlobalExceptionHandler` | ৪ — class annotation · ৫ — 404 handler · ৬ — validation handler · ৭ — catch-all |
| `StudentController` | ৮ — validation চালু |
