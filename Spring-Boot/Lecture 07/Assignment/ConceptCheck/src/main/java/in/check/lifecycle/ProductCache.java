package in.check.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

// TODO ৩: Spring Bean বানাও
public class ProductCache {

    // TODO ৩: Database-এর একটা private field — FIELD injection দিয়ে (constructor দিয়ে না)

    private final Map<Integer, String> cache = new HashMap<>();

    public ProductCache() {
        // TODO ৩: field-টা বানানোর পর এই লাইনটা আনকমেন্ট করো
        // System.out.println("1. constructor  - database is " + (database == null ? "null" : "ready"));
    }

    // TODO ৪: initialization callback — একটা method যেটা Spring নিজে ডাকবে dependency আসার পরে:
    //   "2. @PostConstruct - database is <null/ready>, loading cache" ছাপো,
    //   তারপর cache-এ 1 আর 2 নম্বর product database.load() দিয়ে ভরো

    public String get(int id) {
        return cache.get(id);
    }

    // TODO ৫: destruction callback — Spring container বন্ধের আগে ডাকবে:
    //   cache খালি করো, তারপর "4. @PreDestroy   - cache cleared" ছাপো
}
