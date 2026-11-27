package in.spring.beans;

import org.springframework.stereotype.Component;

@Component("card")
public class CardPayment implements Payment{
	
	public CardPayment() {
		System.out.println("CardPayment bean created ... ");
	}

	@Override
	public void pay() {
		System.out.println("Payment done using Card");
	}

}
