package in.check.profile;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

// TODO ৪: Bean বানাও — কিন্তু শুধু "prod" profile-এ
public class RealNotificationService implements NotificationService {

    @Override
    public String send() {
        // ধরে নাও এখানে আসল Email/SMS পাঠানো হয়
        return "REAL notification sent to user";
    }
}
