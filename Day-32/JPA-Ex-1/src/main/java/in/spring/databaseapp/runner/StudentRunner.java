package in.spring.databaseapp.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.spring.databaseapp.entity.Student;
import in.spring.databaseapp.service.StudentService;

@Component
public class StudentRunner implements CommandLineRunner {

	private StudentService studentService;

	public StudentRunner(StudentService studentService) {
		this.studentService = studentService;
	}

	public void run(String... args) throws Exception {

		Student s1 = new Student();
		s1.setRoll(101);
		s1.setName("Mohan");
		s1.setPer(89.0);

		studentService.saveStudentO(s1);

		Student s2 = new Student();
		s2.setRoll(102);
		s2.setName("Karan");
		s2.setPer(90.11);

		studentService.saveStudentO(s2);

		Student s = studentService.findByRoll(102);
		System.out.println(s);
	}
}
