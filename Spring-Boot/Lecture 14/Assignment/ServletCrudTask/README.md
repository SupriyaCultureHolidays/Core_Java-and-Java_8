# Lecture 14 — Servlet CRUD Assignment

**সময়:** প্রায় ৪৫–৬০ মিনিট  
**Starter project:** `Spring-Boot/Lecture 14/code/ServletCrudDemo`  
**Request collection:** `requests/servlet-crud.http`

Lecture-এর Servlet project-এ `GET` ও `POST`-এর শুরু করা code আছে। সেটাকে validate করা, update/delete যোগ করা এবং HTTP response ঠিকভাবে ফেরত দেওয়া—এই assignment-এর লক্ষ্য। Starter project-টাই edit করো; assignment folder-এ আলাদা copy নেই।

## চালু করে দেখো

1. `ServletCrudDemo` project-এ `.\mvnw.cmd clean package` চালিয়ে `target/crud-app.war` তৈরি করো।
2. WAR-টি Jakarta Servlet API 6.1 সমর্থন করে এমন external Tomcat-এর `webapps` folder-এ deploy করে server চালাও।
3. `requests/servlet-crud.http`-এর request-গুলো চালাও। Default context path `crud-app`; Tomcat configuration বদলালে request file-এ base URL-ও বদলাও।

এই exercise-এ request data query parameter হিসেবে পাঠানো হয়েছে, যাতে `request.getParameter()`-এর ওপর মনোযোগ থাকে. JSON body-কে `getParameter()` নিজে parse করে দেয় না.

## কাজ

1. **Input validation:** `doPost()`-এ `id` parse করার আগে null/blank check করো. id positive integer হতে হবে; `name`, `email` ও `mobile` ফাঁকা হলে `400 Bad Request` ফেরাও. Error response লেখার পর সঙ্গে সঙ্গে `return` করো.
2. **Create:** নতুন id-তে user save করো এবং `201 Created` ও JSON response ফেরাও. একই id আগে থাকলে পুরনো user overwrite না করে `409 Conflict` ফেরাও.
3. **Read:** id না থাকলে সব user, id থাকলে এক user ফেরাও. id ভুল হলে `400`; id সঠিক কিন্তু record না থাকলে `404`. `404` response-এর পরে যেন code `200` দিয়ে null user serialize না করে.
4. **Update:** `UserService`-এ update operation যোগ করে `doPut()` implement করো. এই assignment-এ PUT-এর id ও সব user field query parameter-এ পাঠাও. Record না থাকলে `404`; update হলে `200` ও updated user ফেরাও.
5. **Delete:** `UserService`-এ delete operation যোগ করে `doDelete()` implement করো. সফল হলে `204 No Content` (body ছাড়া); id না থাকলে `400`; record না থাকলে `404`.
6. **Response ও shared state:** JSON response-এ সঠিক `Content-Type` দাও এবং user-এর string field JSON-safe ভাবে serialize করো. Servlet-এর service object একাধিক request-এ share হয়—তাই map-এর concurrent access নিরাপদ রাখার উপায় বেছে নাও.
7. **Manual check:** request collection চালিয়ে status code ও response body মিলিয়ে দেখো. Delete-এর পরে একই id দিয়ে GET করলে `404` আসা উচিত. Server restart করলে in-memory data মুছে যায়—কারণটাও এক বাক্যে লেখো.

## সংক্ষিপ্ত উত্তর

Code-এর পাশে বা খাতায় উত্তর দাও:

1. Browser সরাসরি `UserServlet`-কে চেনে না—Tomcat কীভাবে request-কে Servlet-এ পৌঁছে দেয়?
2. Constructor, `init()`, `service()`/`doGet()` এবং `destroy()`-এর কোনগুলো একবার চলে, কোনগুলো request অনুযায়ী চলে?
3. Servlet API dependency-তে `<scope>provided</scope>` কেন?
4. `request.getParameter()` query/form value পায়; JSON request body পেতে আর কী করতে হবে?
5. External Tomcat-এ `crud-app.war` deploy করলে `/users` mapping-এর পূর্ণ local URL কী হয়?

## জমা দেওয়ার আগে

- Create, read, update, delete—চারটিই কাজ করে.
- Invalid input, duplicate id, missing record—প্রত্যেকটির status সঠিক.
- Error response-এর পরে handler আর success response লেখে না.
- `PUT` update করে; `DELETE` record সরায়; `204` response-এ body নেই.
- `requests/servlet-crud.http`-এর সব request চালিয়ে দেখা হয়েছে.
