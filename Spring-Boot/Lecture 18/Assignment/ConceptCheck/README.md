# Lecture 18 — Concept Check: Profiles ও @Profile

**সময়:** ~২০–২৫ মিনিট · **নোট:** `Spring-Boot/Lecture 18/notes/Notes.pdf` · **লেকচারের কোড:** `Spring-Boot/Lecture 18/code/profileDemo`

ছোট non-web Boot অ্যাপ (কোনো port লাগে না)। Startup শেষে `GreetRunner` ৫টা লাইন ছাপে: active profile, message, code, users আর কোন NotificationService inject হলো।

সব TODO, predict-এর ধাপ আর উত্তর `src/main/java/in/check/profile/ProfileCheckApplication.java`-এর মাথায় ও নিচে আছে। উত্তর অংশ নিজে লিখে, রান করার পরে পড়ো।

## ফাইল

| ফাইল | অবস্থা |
|---|---|
| `application.properties` | রেডি — common মান (সব profile-এ) |
| `application-prod.properties` | রেডি — profile ফাইলের নমুনা |
| `application-dev.properties` | TODO ৭ |
| `application-staging.yml` | TODO ৮ (YAML) |
| `NotificationService` | রেডি — interface |
| `DummyNotificationService`, `RealNotificationService` | TODO ৩, ৪ (`@Profile`) |
| `GreetRunner` | TODO ৫, ৬ (`@Value`) |
| `ProfileCheckApplication` | TODO ১, ২ |

## চালানো (PowerShell, এই ফোল্ডার থেকে)

```powershell
# আগে compile হচ্ছে কি না
.\mvnw.cmd -q clean compile

# ধাপ ১ — কোনো profile ছাড়া
.\mvnw.cmd -q spring-boot:run

# profile দেওয়ার দুই উপায় (একই ফল)
.\mvnw.cmd -q spring-boot:run "-Dspring-boot.run.profiles=dev"
.\mvnw.cmd -q spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=prod"

# environment variable দিয়ে (এই terminal-এ যতক্ষণ থাকবে)
$env:SPRING_PROFILES_ACTIVE="staging"; .\mvnw.cmd -q spring-boot:run
Remove-Item Env:SPRING_PROFILES_ACTIVE   # পরের ধাপের আগে মুছে দাও
```

PowerShell-এ `-D...` অংশটা **double quote-এর ভেতরে** রাখো, নইলে `.` আর `=` ভুলভাবে ভাঙে।

**IntelliJ:** Run ▸ Edit Configurations ▸ *Active profiles* ঘরে `dev` লেখো, অথবা *Program arguments*-এ `--spring.profiles.active=dev`।

**JAR থেকে (ঐচ্ছিক):** `.\mvnw.cmd -q package` তারপর `java -jar target\l18-concept-check-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod` — একই JAR, শুধু profile বদলে আলাদা আচরণ।
