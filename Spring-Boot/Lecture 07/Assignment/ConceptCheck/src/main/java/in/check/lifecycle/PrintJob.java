package in.check.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

// TODO ৬: Spring Bean বানাও, scope prototype
public class PrintJob {

    private static int counter = 0;
    private final int id = ++counter;

    // TODO ৬: এই method-টাকে initialization callback বানাও
    public void open() {
        System.out.println("PrintJob #" + id + " @PostConstruct");
    }

    // TODO ৬: এই method-টাকে destruction callback বানাও
    public void close() {
        System.out.println("PrintJob #" + id + " @PreDestroy");
    }
}
