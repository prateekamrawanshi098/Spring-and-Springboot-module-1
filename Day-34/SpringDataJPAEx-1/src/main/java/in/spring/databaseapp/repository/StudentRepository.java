package in.spring.databaseapp.repository;

import org.springframework.data.repository.CrudRepository;
import in.spring.databaseapp.entity.Student;

public interface StudentRepository extends CrudRepository<Student, Integer>{

}
