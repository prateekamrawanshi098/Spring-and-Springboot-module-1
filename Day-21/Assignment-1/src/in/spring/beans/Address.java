package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {

	@Value("pune")
	private String city;
	
	@Value("Maharashtra")
	private String state;
	
	
	public Address() {
		System.out.println("Address bean created ...");
	}
	
	public void display() {
		System.out.println("city :"+city);
		System.out.println("state :"+state);
	}
	
}
