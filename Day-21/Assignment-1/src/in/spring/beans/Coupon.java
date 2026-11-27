package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Coupon {

	@Value("FESTIVE20")
	private String coupon;
	
	
	
	public Coupon() {
		System.out.println("Coupon bean created ... ");
	}



	public void display() {
		System.out.println("coupon code :"+coupon);
	}
	
}
