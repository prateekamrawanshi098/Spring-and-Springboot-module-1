package in.spring.databaseapp.runner;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.spring.databaseapp.entity.Student;
import in.spring.databaseapp.service.StudentService;

@Component
public class MyRunner implements CommandLineRunner {

	private StudentService studentService;

	public MyRunner(StudentService studentService) {
		super();
		this.studentService = studentService;
	}

	@Override
	public void run(String... args) throws Exception {

		Iterable<Student> allStudents = studentService.findAllStudents();
		int count = 0;
		for (Student s : allStudents) {
			System.out.println(s);
			count++;
		}
		System.out.println("Total students fetched : " + count);
	}

}
