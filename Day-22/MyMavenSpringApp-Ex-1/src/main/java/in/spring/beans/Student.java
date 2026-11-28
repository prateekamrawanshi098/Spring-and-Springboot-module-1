package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student{

	@Value("101")
	private int roll;
	
	@Value("Satish")
	private String name;
	
	
	
	public Student() {
		System.out.println("Student bean created ...");
	}



	public void display() {
		System.out.println("roll:"+roll);
		System.out.println("name:"+name);
	}
}
