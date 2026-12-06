package in.spring.databaseApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.spring.databaseApp.model.Student;
import in.spring.databaseApp.repository.StudentRepository;
import in.spring.databaseApp.repository.StudentRowMapper;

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

	public List<Student> findAllStudents() {
		List<Student> students = studentRepository.findAllStudents();
		return students;
	}

}
