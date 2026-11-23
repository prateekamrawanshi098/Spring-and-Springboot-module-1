package in.spring.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.Student;
import in.spring.conf.AppConf;

public class Usebean {
	
	public static void main(String[] args) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(AppConf.class);
		Student s1=(Student) container.getBean("student");
		Student s2=(Student) container.getBean("student");
		System.out.println(s1==s2);
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());

	}
}
