package in.spring.beans;

import org.springframework.stereotype.Component;

@Component("gaadi")

public class Car {
	
	public Car() {
		System.out.println("Car bean created ...");
	}
	
	public void display() {
		System.out.println("Car display");
	}

}
