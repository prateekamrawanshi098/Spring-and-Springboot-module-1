package in.spring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Order {

	private Customer customer;
	
	private Payment payment;
	
	private Coupon coupon;

	@Autowired
	public Order(Customer customer,@Qualifier("card") Payment payment, Coupon coupon) {
		this.customer = customer;
		this.payment = payment;
		this.coupon = coupon;
		System.out.println("Order bean created ... ");
	}
	
	
	public void placeOrder() {
		customer.display();
		payment.pay();
		coupon.display();
	}
	
}
