package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {
	
	
	private final Car car;
	
	@Value("Maahi")
	private String name;
	
	public Person(Car car) {
		this.car=car;
		System.out.println("Person bean created ... ");
	}
	
	
	public void display() {
		System.out.println("Person name "+name);
		System.out.println("Person car name "+car.getName());
	}
	
}
