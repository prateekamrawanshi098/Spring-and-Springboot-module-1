package in.spring.database;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.spring.database.model.Student;
import in.spring.database.service.StudentService;

@SpringBootApplication
public class SpringJdbcEx1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container;
		container = SpringApplication.run(SpringJdbcEx1Application.class, args);
		
		Student s=container.getBean(Student.class);
		Scanner kb=new Scanner(System.in);
		System.out.println("Enter roll");
		int roll=kb.nextInt();
		System.out.println("Enter name");
		String name =kb.next();
		System.out.println("Enter percentage");
		Double per=kb.nextDouble();
		s.setRoll(roll);
		s.setName(name);
		s.setPer(per);
		StudentService studentService =container.getBean(StudentService.class);
	    studentService.saveStudent(s);
	}

}
