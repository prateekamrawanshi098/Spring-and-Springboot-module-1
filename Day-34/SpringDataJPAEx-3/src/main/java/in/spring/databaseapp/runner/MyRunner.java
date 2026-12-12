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

		boolean result = studentService.deleteStudent(101);
		if (result) {
			System.out.println("rec delete successfully");
		} else {
			System.out.println("Rec not found");
		}

		long count = studentService.getCount();
		System.out.println("Total students are " + count);

	}
}
