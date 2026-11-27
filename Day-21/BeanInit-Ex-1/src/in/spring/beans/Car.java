package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class Car {
	
	private String name;
	
	public Car(@Value("Mercedes")String name) {
		this.name=name;
		System.out.println("Car bean created ...");
	}
	
	public String getName() {
		return name;
	}

}
