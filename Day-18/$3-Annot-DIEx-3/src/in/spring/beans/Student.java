package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private String name;
	
	private int roll;

	public Student() {
		System.out.println("Student bean created");
	}
	
	
	
	@Value("Sumit")
	public void initName(String name) {
		this.name = name;
	}

    @Value("102")
	public void initRoll(int roll) {
		this.roll = roll;
	}


	public void display() {
		System.out.println("Roll "+roll);
		System.out.println("Name "+name);
	}
	
}
