package in.spring.databaseApp.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import in.spring.databaseApp.model.Student;

@Repository
public class StudentRepository {

	private NamedParameterJdbcTemplate np;

	@Autowired
	public StudentRepository(NamedParameterJdbcTemplate np) {
		this.np = np;
	}

	public void saveStudent(Student student) {

		String sql = "INSERT into STUDENTS VALUES(:roll,:name,:per)";

		Map<String, Object> hm = new HashMap<>();
		hm.put("roll", student.getRoll());
		hm.put("name", student.getName());
		hm.put("per", student.getPer());

		int count = np.update(sql, hm);

		System.out.println("Rec inserted : " + count);

	}

	public int getCount() {
		String sql = "SELECT count(*) from STUDENTS";
		int count = np.queryForObject(sql, new HashMap<>(), Integer.class);
		return count;
	}

	public String findById(int roll) {
		String sql = "Select name from STUDENTS where roll=:roll";
		Map<String, Object> hm = new HashMap<>();
		hm.put("roll", roll);
		String name = "";
		try {
			name = np.queryForObject(sql, hm, String.class);
		} catch (EmptyResultDataAccessException ex) {
			name = null;
		}
		return name;
	}

	public List<Student> findAllStudents() {
		List<Student> students = np.query("Select * from Students", new HashMap(),
				new BeanPropertyRowMapper<Student>(Student.class));
		return students;
	}
}
