package in.spring.databaseapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import in.spring.databaseapp.entity.User;

public interface UserRepository extends CrudRepository<User, Integer> {

	Optional<User> findByName(String name);
	
	List<User> findByNameOrEmail(String name,String email);
	
	List<User>findByEmailEndingWith(String email);
	
	List<User> findByAgeGreaterThan(int age);
	
	Long countByEmailIsNull();

}
