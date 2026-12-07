package in.check.scope;

import org.springframework.stereotype.Component;

// ধাপ ৫ক: Bean বানানোর annotation দাও
@Component 
public class CycleB {
    public CycleB(CycleA a) {
        System.out.println("CycleB created");
    }
}
