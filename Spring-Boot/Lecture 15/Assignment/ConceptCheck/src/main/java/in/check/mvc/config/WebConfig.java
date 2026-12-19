package in.check.mvc.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

// TODO ১ — তিনটে annotation: config class, Spring MVC চালু, in.check.mvc package scan
@EnableWebMvc
@ComponentScan("in.check.mvc")
@Configuration
public class WebConfig {
}
