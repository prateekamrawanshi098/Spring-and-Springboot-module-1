package in.spring.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.Car;
import in.spring.beans.Student;

public class UseCar {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext();
		container.register(Car.class);
		container.register(Student.class);
		container.refresh();
	}
}
