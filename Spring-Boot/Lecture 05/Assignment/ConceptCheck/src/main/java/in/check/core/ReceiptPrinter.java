package in.check.core;

// কোনো annotation নেই — এর Bean আসে AppConfig-এর @Bean method থেকে
public class ReceiptPrinter {
    public void print(String item) {
        System.out.println("Receipt printed for " + item);
    }
}
