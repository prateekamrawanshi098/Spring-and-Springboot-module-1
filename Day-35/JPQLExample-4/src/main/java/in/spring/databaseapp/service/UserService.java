package in.spring.databaseapp.service;

import org.springframework.stereotype.Service;

import in.spring.databaseapp.entity.UserNameAgeProjection;
import in.spring.databaseapp.repository.UserRepository;

@Service
public class UserService {

	private UserRepository repo;

	public UserService(UserRepository repo) {
		this.repo = repo;
	}

	public UserNameAgeProjection getAgeNameByMail(String email) {
		return repo.getAgeNameByMail(email);
	}

}
