package in.spring.databaseapp.entity.service;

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

	public List<User> getAllUsers(){
		Sort sort=Sort.by("age");
		return repo.findAll(sort);
	}

}
