package in.spring.app;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.spring.beans.Car;

public class UseCar {
	public static void main(String[] args) {
		AbstractApplicationContext container= new ClassPathXmlApplicationContext("/in/spring/resources/beanconfig.xml");
		Car c= container.getBean(Car.class);
		System.out.println("Car model "+c.getModel());
		c.drive();
		container.close();
	}
}
