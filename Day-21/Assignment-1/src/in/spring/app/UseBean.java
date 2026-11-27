package in.spring.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.Order;
import in.spring.config.AppConfig;

public class UseBean {
	
	public static void main(String[] args) {
		
		ApplicationContext container= new AnnotationConfigApplicationContext(AppConfig.class);
		Order order= container.getBean(Order.class);
		order.placeOrder();
	}

}
