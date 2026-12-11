package in.check.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// TODO ৩: Spring Bean বানাও
public class StoreInfo {

    private final String name;
    private final String city;

    // TODO ৩: name ← property "store.name"
    // TODO ৪: city ← property "store.city", না থাকলে "Kolkata"
    public StoreInfo(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }
}
