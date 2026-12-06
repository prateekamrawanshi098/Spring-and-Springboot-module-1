package in.spring.databaseApp.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.spring.databaseApp.model.Student;

@Repository
public class StudentRepository {

	private JdbcTemplate jdbcTemplate;

	@Autowired
	public StudentRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public void saveStudent(Student student) {

		String sql = "INSERT into STUDENTS VALUES(?,?,?)";
		int count = jdbcTemplate.update(sql, student.getRoll(), student.getName(), student.getPer());

		System.out.println("Rec inserted : " + count);

	}

	public int getCount() {
		String sql = "SELECT count(*) from STUDENTS";
		int count = jdbcTemplate.queryForObject(sql, Integer.class);
		return count;
	}

	public String findById(int roll) {
		String sql = "Select name from STUDENTS where roll=?";
		String name = "";
		try {
			name = jdbcTemplate.queryForObject(sql, String.class, roll);
		} catch (EmptyResultDataAccessException ex) {
			name = null;
		}
		return name;
	}

	public List<Student> findAllStudents() {
		List<Student> students = jdbcTemplate.query("Select * from Students", new BeanPropertyRowMapper<Student>(Student.class));
		return students;
	}
}
