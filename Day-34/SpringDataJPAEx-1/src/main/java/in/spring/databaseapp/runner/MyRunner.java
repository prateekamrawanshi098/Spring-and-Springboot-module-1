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

		Optional<Student> result = studentService.getStudentByRoll(102);
		if (result.isPresent()) {
			Student s = result.get();
			System.out.println(s.getRoll());
			System.out.println(s.getName());
			System.out.println(s.getPer());
		}else {
			System.out.println("REC not found !");
		}

	}

}
