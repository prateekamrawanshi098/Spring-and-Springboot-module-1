package in.spring.beans;

import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private int roll;
	private String name;
	public Student(int roll, String name) {
		System.out.println("Hello");
		this.roll = roll;
		this.name = name;
		System.out.println("Student bean created");
	}
	
	
	
	public Student() {
		System.out.println("Student bean created");
	}



	public void display() {
		System.out.println("Roll "+roll);
		System.out.println("name "+name);
	}

}
