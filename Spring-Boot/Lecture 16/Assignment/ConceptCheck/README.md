# Lecture 16 — Concept Check: DTO ও Validation

**সময়:** ~২০–২৫ মিনিট · **DB লাগবে না** (data memory-র Map-এ) · **Port:** `8116`

সব নির্দেশ, TODO তালিকা, ৫টা predict-ধাপ আর উত্তর আছে
`src/main/java/in/check/dto/DtoCheckApplication.java`-এর উপরে ও নিচে। আগে TODO ১–৬ লেখো, তারপর ধাপগুলো।

## চালানো

```powershell
.\mvnw.cmd -q clean compile        # skeleton আগে থেকেই compile হয়
.\mvnw.cmd spring-boot:run          # বা IDE থেকে DtoCheckApplication চালাও
```

## Request (ConceptCheck ফোল্ডার থেকে PowerShell)

```powershell
curl.exe -i -X POST http://localhost:8116/api/students -H "Content-Type: application/json" -d "@requests/good.json"
curl.exe -i -X POST http://localhost:8116/api/students -H "Content-Type: application/json" -d "@requests/bad.json"
curl.exe -i -X POST http://localhost:8116/api/students -H "Content-Type: application/json" -d "@requests/sneaky.json"
curl.exe -i -X POST http://localhost:8116/api/students -H "Content-Type: application/json" -d "@requests/spaces.json"
curl.exe -i http://localhost:8116/api/students
curl.exe -i http://localhost:8116/api/students/2
```

| File | কী আছে |
|---|---|
| `good.json` | সব ঠিক — name, email, age 21 |
| `bad.json` | name ফাঁকা, email ভুল, age 15 |
| `sneaky.json` | ঠিক data + বাড়তি `id: 999`, `role: "ADMIN"`, `deleted: true` |
| `spaces.json` | name = `"   "` (শুধু space) |

## কোন TODO কোথায়

| TODO | File | বিষয় |
|---|---|---|
| ১, ২ | `DtoCheckApplication.java` | Boot অ্যাপ চালু |
| ৩ | `dto/CreateStudentRequestDto.java` | `@NotBlank`, `@Size`, `@Email`, `@NotNull`, `@Min` + message |
| ৪ | `service/StudentService.java` | Request DTO → Entity (server-controlled field বসানো) |
| ৫ | `service/StudentService.java` | Entity → Response DTO |
| ৬ | `controller/StudentController.java` | `@Valid @RequestBody` |
