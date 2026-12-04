package in.spring.database.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import in.spring.database.model.Student;
import in.spring.database.repository.StudentRepository;

@Service
public class StudentService {

	private StudentRepository studentRepository;

	@Autowired
	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public void saveStudent(Student student) {
		studentRepository.saveStudent(student);
	}

	public int getCount() {
		int count = studentRepository.getCount();
		return count;
	}

	public String findById(int roll) {
		String name = studentRepository.findById(roll);
		return name;
	}

}
