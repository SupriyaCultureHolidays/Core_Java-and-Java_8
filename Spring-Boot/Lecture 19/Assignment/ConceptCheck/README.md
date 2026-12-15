# Lecture 19 — Concept Check: Filter

**সময়:** ~২০–২৫ মিনিট · **Port:** 8119

সব নির্দেশ, ধাপ আর উত্তর আছে `src/main/java/in/check/filter/FilterCheckApplication.java`-এর উপরে-নিচে।
তুমি শুধু `// TODO n` লাইনগুলো লিখবে (৮টা) — বাকি সব রেডি, আর skeleton এখনই compile হয়।

| ফাইল | কী লিখবে |
|---|---|
| `FilterCheckApplication.java` | TODO ১–২: main annotation, অ্যাপ চালু |
| `filter/ApiKeyFilter.java` | TODO ৩–৫: Filter + bean + `@Order(1)`, key ভুল হলে 401 + return, নইলে `chain.doFilter` |
| `filter/TimingFilter.java` | TODO ৬–৮: Filter + bean + `@Order(2)`, `X-Request-ID` header, `try`/`finally` |

## চালানো

```powershell
.\mvnw.cmd spring-boot:run
```

তারপর আরেকটা terminal-এ (বা `requests/filter-check.http` থেকে):

```powershell
curl.exe -i http://localhost:8119/api/hello -H "x-api-key: secret123"
curl.exe -i http://localhost:8119/api/hello
curl.exe -i http://localhost:8119/api/boom -H "x-api-key: secret123"
```

প্রতিটা ধাপে আগে `// ধাপ N -> ?`-এ predict লেখো, তারপর রান করে console-এর filter লাইন আর response-এর status/header মেলাও। কোড বদলালে অ্যাপ restart করো। উত্তর ফাইলের একদম নিচে — রান করার পরে পড়ো।
