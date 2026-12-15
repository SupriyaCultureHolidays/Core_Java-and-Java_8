package in.check.filter.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        System.out.println("      Controller");
        return "Hello";
    }

    @GetMapping("/boom")
    public String boom() {
        System.out.println("      Controller (boom)");
        throw new IllegalStateException("boom");
    }
}
