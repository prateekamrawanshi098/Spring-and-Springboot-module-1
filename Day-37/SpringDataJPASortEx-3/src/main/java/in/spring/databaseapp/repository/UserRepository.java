package in.spring.databaseapp.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import in.spring.databaseapp.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	List<User> findByNameStartsWith(String name, Sort sort);

}
