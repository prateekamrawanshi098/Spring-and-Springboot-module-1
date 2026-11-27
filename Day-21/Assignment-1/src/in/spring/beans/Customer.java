package in.spring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Customer {

	@Value("101")
	private int id;
	
	@Value("Sachin")
	private String name;
	
	private Address add;
	
	@Autowired
	public Customer(Address add) {
		this.add=add;
		System.out.println("Customer bean created and address injectced ... ");
	}
	
	public void display() {
		System.out.println("Customer id :"+id);
		System.out.println("Customer name :"+name);
		System.out.println("Customer Address :");
		add.display();
	}
	
}
