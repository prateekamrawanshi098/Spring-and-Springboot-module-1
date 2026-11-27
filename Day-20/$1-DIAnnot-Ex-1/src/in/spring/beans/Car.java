package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Car {
	
	@Value("AUDI")
	private String name;

	public Car() {
		System.out.println("Car bean created");
	}
	
	public String getName() {
		return name;
	}
	
}
