package in.spring.databaseapp.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.spring.databaseapp.entity.User;

public interface UserRepository extends CrudRepository<User,Integer>{

	@Query("SELECT u from User u where u.email=:email")
	User showByEmail(String email);
	
	
}
