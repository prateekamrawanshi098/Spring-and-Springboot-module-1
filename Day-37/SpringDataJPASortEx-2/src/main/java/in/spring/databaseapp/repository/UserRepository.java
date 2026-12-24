package in.spring.databaseapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.spring.databaseapp.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	
	
	
}
