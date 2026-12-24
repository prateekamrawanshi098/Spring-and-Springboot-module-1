package in.spring.databaseapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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

	public List<User> getAllUsersPaginated(int pageNo){
		Pageable pg=PageRequest.of(pageNo, 3);
		Page<User>page=repo.findAll(pg);
		return page.getContent();
	}

}
