package in.spring.databaseapp.service;

import org.springframework.stereotype.Service;

import in.spring.databaseapp.entity.Student;
import in.spring.databaseapp.repository.StudentRepository;

@Service
public class StudentService {

	private StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public void saveStudentO(Student student) {
		studentRepository.saveStudent(student);
	}

	public Student findByRoll(int roll) {
		Student s = studentRepository.findByRoll(roll);
		return s;
	}

}
