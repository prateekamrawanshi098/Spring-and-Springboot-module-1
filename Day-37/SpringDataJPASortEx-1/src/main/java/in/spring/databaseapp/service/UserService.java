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

	public List<User> getAllUserAsc() {
		Sort.Order order = Sort.Order.asc("age");
		Sort sort = Sort.by(order);
		return repo.findAll(sort);
	}
	
	public List<User> getAllUserdesc(){
		Sort.Order order=Sort.Order.desc("age");
		Sort sort=Sort.by(order);
		return repo.findAll(sort);
	}

}
