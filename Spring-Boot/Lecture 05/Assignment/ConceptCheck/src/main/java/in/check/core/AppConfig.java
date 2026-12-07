package in.check.core;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

// TODO ১: দুটো annotation — "এটা config ক্লাস" আর "এই package-এ @Component খুঁজে বের করো"
@Component
@ComponentScan("in.check.core")
public class AppConfig {

    // TODO ৫: ReceiptPrinter-এ @Component নেই (ধরে নাও third-party JAR-এর ক্লাস)।
    // এমন একটা method লেখো যেটা new ReceiptPrinter() রিটার্ন করে, আর Spring যেন
    // সেটাকে Bean হিসেবে রাখে।
    @Bean
    public ReceiptPrinter receiptPrinter() {
        return new ReceiptPrinter();
    }
}
