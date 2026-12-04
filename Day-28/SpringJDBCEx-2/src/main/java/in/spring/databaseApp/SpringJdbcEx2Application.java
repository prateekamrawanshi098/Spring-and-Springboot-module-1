package in.spring.databaseApp;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.spring.databaseApp.model.Student;
import in.spring.databaseApp.service.StudentService;

@SpringBootApplication
public class SpringJdbcEx2Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container;
		container = SpringApplication.run(SpringJdbcEx2Application.class, args);
		StudentService studentService = container.getBean(StudentService.class);
		Student s = container.getBean(Student.class);
		Scanner kb = new Scanner(System.in);
		String choice;

		do {
			System.out.println("Enter roll");
			int roll = kb.nextInt();
			System.out.println("Enter name");
			String name = kb.next();
			System.out.println("Enter percentage");
			Double per = kb.nextDouble();
			s.setRoll(roll);
			s.setName(name);
			s.setPer(per);
			studentService.saveStudent(s);
			System.out.println("Any more ? " + "Yes/No");
			choice = kb.next();
		} while (choice.equalsIgnoreCase("YES"));

		int totalCount = studentService.getCount();
		System.out.println("Total number of records in Student : " + totalCount);
		System.out.println("Enter roll to find student");
		int roll = kb.nextInt();
		String name = studentService.findById(roll);
		if (name == null) {
			System.out.println("Record not found");
		}
		System.out.println("name of student is " + name);
	}


}
