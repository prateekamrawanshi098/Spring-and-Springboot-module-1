package in.spring.beans;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private int roll;
	private String name;
	private Map<String,Integer>marks;
	
	public Student(@Value("${student.roll}")int roll, @Value("${student.name}")String name, @Value("#{${student.marks}}")Map<String,Integer> marks) {
		this.name=name;
		this.roll=roll;
		this.marks=marks;
	}

	public void display() {
		System.out.println(roll+"\n"+name+"\n"+marks);
	}
}
