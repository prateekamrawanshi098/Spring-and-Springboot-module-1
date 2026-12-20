package in.spring.databaseapp.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.spring.databaseapp.entity.User;
import in.spring.databaseapp.entity.UserNameAgeProjection;

public interface UserRepository extends CrudRepository<User, Integer> {

	@Query("Select u.name as name,u.age as age from User u where u.email=:email")
	UserNameAgeProjection getAgeNameByMail(String email);

}
