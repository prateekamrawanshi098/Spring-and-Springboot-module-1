package in.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import in.spring.beans.Car;

@Configuration
@ComponentScan(basePackages="in.spring.beans")
public class AppConfig {


	@Bean
	@Lazy
	public Car car() {
		return new Car("RR");
	}
	
}
