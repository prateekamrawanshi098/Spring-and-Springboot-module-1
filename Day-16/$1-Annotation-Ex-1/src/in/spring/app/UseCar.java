package in.spring.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.Car;

public class UseCar {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext();
		container.register(Car.class);
		container.refresh();
		Car c= (Car) container.getBean("car");
		c.display();
	}
}
