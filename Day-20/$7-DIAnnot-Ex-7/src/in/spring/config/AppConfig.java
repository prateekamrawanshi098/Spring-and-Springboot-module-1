package in.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import in.spring.beans.Car;

@Configuration
@ComponentScan(basePackages = "in.spring.beans")
public class AppConfig {
	
	@Bean
	public Car car1() {
		return new Car("BMW");
	}
	
	@Bean
	public Car car2() {
		return new Car("AUDI");
	}
	
	@Bean
	@Primary
	public Car car3() {
		return new Car("XUV");
	}

}
