package in.spring.databaseapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import in.spring.databaseapp.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	@Query("From User u where u.email like '%gmail.com' order by u.name desc")
	List<User> AllGmailUsers();

}
