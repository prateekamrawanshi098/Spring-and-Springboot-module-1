package in.spring.databaseapp.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import in.spring.databaseapp.entity.User;
import in.spring.databaseapp.repository.UserRepository;

@Service
public class UserService {

	private UserRepository repo;

	public UserService(UserRepository repo) {
		super();
		this.repo = repo;
	}

	public List<User> getAllUserByName(String name) {
		
		Sort sort=Sort.by("age");
		return repo.findByNameStartsWith(name, sort);
		
	}

}
