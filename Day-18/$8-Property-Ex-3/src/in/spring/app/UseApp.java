package in.spring.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.Student;
import in.spring.config.AppConfig;

public class UseApp {
	
	public static void main(String[] args) {
		
		ApplicationContext container= new AnnotationConfigApplicationContext(AppConfig.class);
		Student s= (Student)container.getBean("student");
		s.display();
		
	}

}
