package in.spring.databaseapp.repository;

import org.springframework.data.repository.CrudRepository;

import in.spring.databaseapp.entity.User;

public interface UserRepository extends CrudRepository<User, Integer> {
	
	
	
}
