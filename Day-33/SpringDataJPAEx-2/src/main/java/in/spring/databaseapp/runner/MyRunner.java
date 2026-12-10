package in.spring.databaseapp.runner;

import java.util.List;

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

		Student s1 = new Student();
		s1.setRoll(101);
		s1.setName("Pawan");
		s1.setPer(99.7);

		Student s2 = new Student();
		s2.setRoll(102);
		s2.setName("Madhu");
		s2.setPer(86.7);

		Student s3 = new Student();
		s3.setRoll(103);
		s3.setName("Dhawan");
		s3.setPer(89.7);

		Student s4 = new Student();
		
		s4.setRoll(104);
		s4.setName("Maahi");
		s4.setPer(76.7);

		List<Student> sList = List.of(s1, s2, s3, s4);

		studentService.saveAllStudents(sList);

	}

}
