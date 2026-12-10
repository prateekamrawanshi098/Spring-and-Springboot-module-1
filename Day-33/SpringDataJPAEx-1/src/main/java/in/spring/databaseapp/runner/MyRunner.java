package in.spring.databaseapp.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.spring.databaseapp.entity.Student;
import in.spring.databaseapp.service.StudentService;

@Component
public class MyRunner implements CommandLineRunner{
	
	private StudentService studentService;
	
	

	public MyRunner(StudentService studentService) {
		super();
		this.studentService = studentService;
	}

	@Override
	public void run(String... args) throws Exception {
		
		Student s1 =new Student();
		s1.setRoll(101);
		s1.setName("Pawan");
		s1.setPer(89.7);
		
		studentService.saveStudent(s1);
		
		Student s2 =new Student();
		s2.setRoll(102);
		s2.setName("Madhu");
		s2.setPer(76.7);
		
		studentService.saveStudent(s2);
		
	}
	
	

}
