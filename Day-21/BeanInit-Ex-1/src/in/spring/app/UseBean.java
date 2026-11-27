package in.spring.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.Car;
import in.spring.config.AppConfig;

public class UseBean {
	
	public static void main(String[] args) {
		
		ApplicationContext container= new AnnotationConfigApplicationContext(AppConfig.class);
		System.out.println("container started ...");
		Car car= container.getBean(Car.class);
		
	}

}
