package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private String name;
	
	@Value("${student.roll}")
	private int roll;

	public Student(	@Value("${student.name}")String name, 	@Value("${student.roll}")int roll) {
		this.name = name;
		this.roll = roll;
	}

	public void display() {
		System.out.println("Roll "+roll);
		System.out.println("Name "+name);
	}
	
}
