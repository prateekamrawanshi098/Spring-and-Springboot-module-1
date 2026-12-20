package in.spring.databaseapp.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.spring.databaseapp.entity.User;

public interface UserRepository extends CrudRepository<User, Integer> {

	@Query("Select u.age from User u where u.email=:email")
	int getAgeByMail(String email);

}
