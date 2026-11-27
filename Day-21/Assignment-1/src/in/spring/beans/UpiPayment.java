package in.spring.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("upi")
@Primary
public class UpiPayment implements Payment{
	
	public UpiPayment() {
		System.out.println("UpiPayment bean created ... ");
	}

	@Override
	public void pay() {
		System.out.println("Payment done using UPI");
	}

}
