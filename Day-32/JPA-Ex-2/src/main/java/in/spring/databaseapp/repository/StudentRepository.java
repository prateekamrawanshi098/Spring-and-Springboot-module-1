package in.spring.databaseapp.repository;

import org.springframework.stereotype.Repository;

import in.spring.databaseapp.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class StudentRepository {

	private EntityManager entityManager;

	public StudentRepository(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	public void saveStudent(Student student) {
		entityManager.persist(student);
	}

	public Student findByRoll(int roll) {
		Student s = entityManager.find(Student.class, roll);
		return s;
	}

}
