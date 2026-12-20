package in.spring.databaseapp.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.spring.databaseapp.entity.User;
import jakarta.transaction.Transactional;

public interface UserRepository extends CrudRepository<User, Integer> {

	
	
	@Transactional
	@Modifying
	@Query("Update User u set u.age=:age,u.name=:name where u.id=:id")
	int UpdateNameAge(int id,String name, int age);
	
	
}
