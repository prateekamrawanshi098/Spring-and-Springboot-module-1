package in.spring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {
	
	
	private Car car;
	
	@Value("Maahi")
	private String name;
	
	public Person() {
		System.out.println("Person bean created ... ");
	}
	
	@Autowired
	public void setCar(Car car) {
		this.car=car;
	}
	
	public void display() {
		System.out.println("Person name "+name);
		System.out.println("Person car name "+car.getName());
	}
	
}
