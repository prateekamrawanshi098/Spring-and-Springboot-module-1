package in.spring.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.Student;
import in.spring.config.AppConfig;

public class UseStudent {
	
	public static void main(String[] args) {
		
		ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
		Student s1=(Student) container.getBean("s1");	
		Student s2=(Student) container.getBean("s2");	
		s1.display();
		s2.display();
		System.out.println(s1==s2);
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
	}

}
