# Lecture 08 — Concept Check: XML-based Configuration

নোট: `spring-boot.html` sec-58 থেকে sec-65 · সময়: ~১০ মিনিট · **কোনো প্রজেক্ট বানাতে হবে না**

XML config এখন শুধু পুরনো (legacy) প্রজেক্টে দেখা যায় — নতুন কোডে, বিশেষ করে Spring Boot-এ, আমরা annotation-ই লিখব। তাই লক্ষ্য একটাই: **এমন XML দেখলে পড়ে বুঝতে পারা।** নিচের XML-টা পড়ো, তারপর প্রশ্নগুলোর উত্তর মনে মনে বা খাতায় দাও, তারপর উত্তর খুলে মেলাও।

```xml
<!-- resources/app.xml -->
<bean id="sms"    class="in.check.SmsSender"/>
<bean id="email"  class="in.check.EmailSender"/>

<bean id="alerts" class="in.check.AlertService" init-method="start" destroy-method="stop">
    <constructor-arg ref="sms"/>
</bean>

<bean id="report" class="in.check.Report" scope="prototype" init-method="open" destroy-method="close"/>
```

ধরে নাও: `SmsSender` আর `EmailSender` দুটোই `Sender` interface implement করে। `AlertService(Sender sender)` constructor-এ "AlertService created" ছাপে; `start()`/`stop()` ছাপে "alerts started"/"alerts stopped"। `Report`-এর constructor ছাপে "Report created", `open()`/`close()` ছাপে "report opened"/"report closed"।

```java
ClassPathXmlApplicationContext c = new ClassPathXmlApplicationContext("app.xml");
System.out.println("--- context ready ---");
c.getBean("alerts", AlertService.class).alert("Book due tomorrow");
c.getBean("report", Report.class);
c.getBean("report", Report.class);
c.close();
```

## প্রশ্ন

1. `--- context ready ---`-এর **আগে** কোন কোন লাইন ছাপা হবে?
2. alert কোন channel-এ যাবে? **Java-র একটা লাইনও না ছুঁয়ে** email-এ পাঠাতে কী বদলাবে?
3. `c.getBean("alerts")` আর `c.getBean("alerts", AlertService.class)` — কোনটায় cast লাগে, কেন?
4. `c.getBean(Sender.class)` চাইলে কী হবে?
5. পুরো প্রোগ্রামে "report closed" কতবার ছাপা হবে? "alerts stopped"?
6. XML দিয়ে constructor আর setter injection হয়, কিন্তু field injection হয় না — কেন?
7. প্রতিটা XML জিনিসের annotation-সমতুল্য লেখো: `<bean id class>` · `<constructor-arg ref>` · `scope="prototype"` · `init-method` / `destroy-method` · `ClassPathXmlApplicationContext`

<details>
<summary><b>উত্তর — নিজে ভাবার পরে খোলো</b> (এই XML Spring 7.0.7-এ চালিয়ে মিলিয়ে নেওয়া)</summary>

পুরো output:

```
AlertService created
alerts started
--- context ready ---
SMS: Book due tomorrow
Report created
report opened
Report created
report opened
alerts stopped
```

1. `AlertService created`, `alerts started` — singleton (ডিফল্ট) eager, তাই context চালু হতেই তৈরি আর init-method চলে। (`sms`, `email`-ও তৈরি হয়, কিন্তু ওদের কিছু ছাপার নেই।) `report` prototype, তাই তখন তৈরি হয় না।
2. SMS — কারণ `ref="sms"`। Email চাইলে শুধু XML-এ `ref="email"`। কোন implementation যাবে সেটা `ref`-এর id-ই ঠিক করে, তাই XML-এ `@Primary`/`@Qualifier` লাগে না।
3. শুধু id দিলে `getBean` রিটার্ন করে `Object` → `(AlertService)` cast লাগে। id + type দিলে cast লাগে না, ভুল type-এর ঝুঁকিও নেই — সবচেয়ে ভালো উপায়।
4. `NoUniqueBeanDefinitionException` — `Sender` type-এর Bean দুটো (sms, email), কোনটা দেবে বুঝতে পারে না।
5. "report closed" **একবারও না** — prototype Bean হাতে দেওয়ার পর Spring আর manage করে না, তাই destroy callback নেই। "alerts stopped" একবার — singleton, `close()`-এর সময়।
6. Field সাধারণত `private`। XML থেকে container শুধু constructor বা public setter ডাকতে পারে; private field-এ লেখার উপায় নেই। (annotation-এ `@Autowired` reflection দিয়ে private field-এও ঢোকে।)
7. `@Component` বা `@Bean` · constructor injection (একটা constructor থাকলে `@Autowired`-ও লাগে না) · `@Scope("prototype")` · `@PostConstruct` / `@PreDestroy` (বা `@Bean(initMethod, destroyMethod)`) · `AnnotationConfigApplicationContext`

</details>
