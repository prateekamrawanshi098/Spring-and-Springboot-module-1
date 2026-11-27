package in.spring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {
	
	
	private  Car car;
	
	@Value("Chhavi")
	private String name;
	
	@Autowired
	public Person(@Qualifier("car2")Car car) {
		this.car=car;
		System.out.println("Person bean created ... ");
	}
	
	
	public void display() {
		System.out.println("Person name "+name);
		System.out.println("Person car name "+car.getName());
	}
	
}
