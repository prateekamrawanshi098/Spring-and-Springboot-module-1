package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	@Value("Ravi")
	private String name;
	
	@Value("101")
	private int roll;

	public Student() {
		System.out.println("Student bean created");
	}
	
	public void display() {
		System.out.println("Roll "+roll);
		System.out.println("Name "+name);
	}
	
}
