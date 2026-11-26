package in.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import in.spring.beans.Student;

@Configuration
@ComponentScan(basePackages = "in.spring.beans")
public class AppConfig {

	@Bean
	public Student student() {
		System.out.println();
		return new Student(103,"Rohit");
	}

	@Bean
	public Student s1() {
		System.out.println("s1");
		return new Student(101,"Karan");
	}
	
	@Bean
	public Student s2() {
		System.out.println("s2");
		return new Student(102,"Dharam");
	}
}
