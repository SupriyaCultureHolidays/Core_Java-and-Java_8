package in.check.profile;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

// TODO ৩: Bean বানাও — কিন্তু শুধু "dev" profile-এ আর কোনো profile না দিলে (default)
public class DummyNotificationService implements NotificationService {

    @Override
    public String send() {
        // কোনো আসল Email/SMS যায় না — শুধু test-এর জন্য
        return "DUMMY notification (nothing sent)";
    }
}
