package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private String name;
	
	private int roll;

		
	public Student(@Value("Soumya")String name,@Value("104")int roll) {
		this.name = name;
		this.roll = roll;
		System.out.println("Student bean created");
	}


	public void display() {
		System.out.println("Roll "+roll);
		System.out.println("Name "+name);
	}
	
}
