package in.spring.databaseapp.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.spring.databaseapp.entity.User;

public interface UserRepository extends CrudRepository<User,Integer>{

	@Query(value="SELECT * from Users where email=?1",nativeQuery = true)
	User showByEmail(String email);
	
	
}
