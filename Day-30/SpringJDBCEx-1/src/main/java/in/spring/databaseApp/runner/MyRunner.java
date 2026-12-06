package in.spring.databaseApp.runner;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.spring.databaseApp.model.Student;
import in.spring.databaseApp.service.StudentService;

@Component
public class MyRunner implements CommandLineRunner {

	private StudentService studentService;

	@Autowired
	public MyRunner(StudentService studentService) {
		this.studentService = studentService;
	}

	@Override
	public void run(String... args) throws Exception {
		Student s = new Student();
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

		System.out.println("ALL STUDENTS records");
		List<Student> students = studentService.findAllStudents();
		System.out.println(students);
	}

}
