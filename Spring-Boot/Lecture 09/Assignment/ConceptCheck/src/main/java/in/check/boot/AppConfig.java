package in.check.boot;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// রেডি — শুধু ধাপ ৪-এ "//@Bean"-এর comment তুলবে।
// Executor = কাজ চালানোর জন্য thread pool; এখানে শুধু এটা দেখতে যে আমাদের Bean থাকলে Boot কী করে।
@Configuration
public class AppConfig {

    //@Bean
    public Executor myExecutor() {
        return Executors.newSingleThreadExecutor();
    }
}
