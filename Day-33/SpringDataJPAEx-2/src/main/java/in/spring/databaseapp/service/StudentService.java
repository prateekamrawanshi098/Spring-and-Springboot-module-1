package in.spring.databaseapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.spring.databaseapp.entity.Student;
import in.spring.databaseapp.repository.StudentRepository;

@Service
public class StudentService {
	
	private StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
		System.out.println(studentRepository.getClass().getName());
	}
	
	public void saveAllStudents(List<Student>sList) {
		studentRepository.saveAll(sList);
	}


}
