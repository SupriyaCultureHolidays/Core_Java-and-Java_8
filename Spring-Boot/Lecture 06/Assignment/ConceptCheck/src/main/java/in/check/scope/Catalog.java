package in.check.scope;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

// TODO ২: Spring Bean বানাও (scope কিছু দেবে না — ডিফল্ট কী হয় দেখবে)
@Component
public class Catalog {
    public Catalog() {
        System.out.println("Catalog created");
    }
}
