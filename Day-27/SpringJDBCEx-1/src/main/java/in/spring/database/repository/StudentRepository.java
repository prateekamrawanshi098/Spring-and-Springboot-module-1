package in.spring.database.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.spring.database.model.Student;

@Repository
public class StudentRepository {
	
	private JdbcTemplate jdbcTemplate;

	
	@Autowired
	public StudentRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public void saveStudent(Student student) {
		
		String sql = "INSERT into STUDENTS VALUES(?,?,?)";
		int count = jdbcTemplate.update(sql,student.getRoll(),
				            student.getName(),
				            student.getPer());
		
		System.out.println("Rec inserted : "+count);
		
	}
}
