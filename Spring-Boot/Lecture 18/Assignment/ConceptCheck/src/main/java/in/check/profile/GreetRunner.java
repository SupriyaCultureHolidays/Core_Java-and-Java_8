package in.check.profile;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

// startup শেষে Boot নিজেই run() ডাকে (Lecture 10) — এখানে কিছু লিখতে হবে না
@Component
public class GreetRunner implements CommandLineRunner {

    // TODO ৫: property "app.welcome.message"
    private String message;

    // TODO ৫: property "app.welcome.code"
    private int code;

    // TODO ৬: property "app.welcome.users" (comma-separated → List)
    private List<String> users;

    private final NotificationService notificationService;
    private final Environment environment;

    // কোন NotificationService আসবে? — যেটা active profile-এ Bean হয়েছে
    public GreetRunner(NotificationService notificationService, Environment environment) {
        this.notificationService = notificationService;
        this.environment = environment;
    }

    @Override
    public void run(String... args) {
        System.out.println("active profiles : " + Arrays.toString(environment.getActiveProfiles()));
        System.out.println("message         : " + message);
        System.out.println("code            : " + code);
        System.out.println("users           : " + users);
        System.out.println("notification    : " + notificationService.send());
    }
}
