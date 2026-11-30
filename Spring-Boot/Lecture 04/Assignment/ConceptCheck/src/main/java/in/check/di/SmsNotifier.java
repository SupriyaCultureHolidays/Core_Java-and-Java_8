package in.check.di;

// TODO ১: Notifier implement করো — send() "SMS: <message>" ছাপবে
//         (EmailNotifier.java দেখে নিতে পারো)
public class SmsNotifier implements Notifier{
    @Override 
    public void send(String message){
        System.out.println("SMS: " + message);
    }
}
