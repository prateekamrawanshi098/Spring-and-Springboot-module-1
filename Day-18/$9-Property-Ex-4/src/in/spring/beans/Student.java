package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	@Value("${student.name:Krishna}")
	private String name;
	
	@Value("${student.roll}")
	private int roll;



	public void display() {
		System.out.println("Roll "+roll);
		System.out.println("Name "+name);
	}
	
}
