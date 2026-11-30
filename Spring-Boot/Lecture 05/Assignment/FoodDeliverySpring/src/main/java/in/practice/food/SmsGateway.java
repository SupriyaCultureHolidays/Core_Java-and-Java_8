// ধরে নাও এই ক্লাসটা একটা third-party JAR থেকে এসেছে (যেমন কোনো SMS কোম্পানির SDK) —
// তুমি এর source code বদলাতে পারো না, তাই এর উপর @Component বসানোর উপায় নেই (sec-31)।
// তাই এটা Spring-এ ঢুকবে AppConfig-এর @Bean মেথড দিয়ে — অবজেক্ট বানাবো আমরা,
// ম্যানেজ করবে Spring (sec-32)।
//
// নিয়ম: এই ফাইলে কোনো Spring annotation বসাবে না — "third-party" ভান করো।
package in.practice.food;

public class SmsGateway {

    // private final String senderId — যেমন "FOODAPP"

    // constructor — SmsGateway(String senderId)

    // send(String message)
    // — "SMS sent [<senderId>]: <message>" print করবে
}
