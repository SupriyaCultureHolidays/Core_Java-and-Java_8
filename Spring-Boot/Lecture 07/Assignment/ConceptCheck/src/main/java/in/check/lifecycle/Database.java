package in.check.lifecycle;

import org.springframework.stereotype.Component;

// TODO ২: Spring Bean বানাও
@Component
public class Database {
    public String load(int id) {
        return "Product-" + id;
    }
}
