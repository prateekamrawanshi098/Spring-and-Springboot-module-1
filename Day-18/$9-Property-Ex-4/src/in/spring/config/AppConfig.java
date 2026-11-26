package in.spring.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "in.spring.beans")
@PropertySource("classpath:/in/spring/resources/student.properties")
public class AppConfig {

}
