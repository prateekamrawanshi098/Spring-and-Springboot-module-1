package in.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import in.spring.beans.Car;
import in.spring.beans.Person;

@Configuration
public class AppConfig {
	
	@Bean
	public Car car() {
		Car c=new Car("BMW");
		return c;
	}
	
	@Bean
	public Person person(Car c) {
		Person p=new Person("Amit",c);
		return p;
	}
	

}
