package in.check.scope;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

// TODO ৫: Spring Bean বানাও, কিন্তু startup-এ যেন তৈরি না হয় — কেউ চাইলে তখন
@Component
@Lazy
public class ReportGenerator {
    public ReportGenerator() {
        System.out.println("ReportGenerator created (heavy!)");
    }
}
