package in.spring.beans;

import org.springframework.stereotype.Component;

@Component("chhatra")
public class Student {
	
	public Student() {
		System.out.println("Student bean created ...");
	}
	
	public void display() {
		System.out.println("Student display");
	}

}
