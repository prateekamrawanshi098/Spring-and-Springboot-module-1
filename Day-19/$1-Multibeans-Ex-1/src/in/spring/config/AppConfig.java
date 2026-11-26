package in.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.spring.beans.Student;

@Configuration
public class AppConfig {

	@Bean
	public Student s1() {
		return new Student(101,"Karan");
	}
	
	@Bean
	public Student s2() {
		return new Student(102,"Dharam");
	}
}
