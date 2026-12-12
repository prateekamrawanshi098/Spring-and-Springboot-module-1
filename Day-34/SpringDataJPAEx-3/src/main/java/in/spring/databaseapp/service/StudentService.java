package in.spring.databaseapp.service;

import java.util.List;
import java.util.Optional;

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

	public void saveAllStudents(List<Student> sList) {
		studentRepository.saveAll(sList);
	}

	public Optional<Student> getStudentByRoll(Integer roll) {
		return studentRepository.findById(roll);
	}

	public Iterable<Student> findAllStudents() {
		return studentRepository.findAll();
	}

	public boolean deleteStudent(int roll) {
		if (studentRepository.existsById(roll)) {
			studentRepository.deleteById(roll);
			return true;
		}
		return false;
	}

	public long getCount() {
		return studentRepository.count();
	}

}
