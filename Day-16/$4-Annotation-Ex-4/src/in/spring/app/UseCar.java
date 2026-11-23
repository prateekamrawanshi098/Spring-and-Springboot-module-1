package in.spring.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.spring.beans.Car;
import in.spring.beans.Student;

public class UseCar {
	public static void main(String[] args) {
    ApplicationContext container = new ClassPathXmlApplicationContext("/in/spring/resources/beanconfig.xml");		
    Car car=(Car) container.getBean("gaadi");
    Student student=(Student) container.getBean("chhatra");
    car.display();
    student.display();
	}
}
