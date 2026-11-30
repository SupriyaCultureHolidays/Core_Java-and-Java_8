package in.check.scope;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

// ধাপ ৫-এর জন্য — এখন Bean না, তাই কোনো সমস্যা নেই।
// ধাপ ৫ক: এখানে আর CycleB-তে Bean বানানোর annotation দাও।
public class CycleA {
    public CycleA(CycleB b) {                  // ধাপ ৫খ: এই parameter-এ কী দিলে cycle ভাঙে?
        System.out.println("CycleA created");
    }
}
