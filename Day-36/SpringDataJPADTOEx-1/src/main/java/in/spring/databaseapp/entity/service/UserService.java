package in.spring.databaseapp.entity.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import in.spring.databaseapp.dto.UserDTO;
import in.spring.databaseapp.entity.User;
import in.spring.databaseapp.repository.UserRepository;

@Service
public class UserService {

	private UserRepository repo;

	public UserService(UserRepository repo) {
		super();
		this.repo = repo;
	}
	
	public void saveUser(User user) {
		repo.save(user);
	}
	
	public UserDTO getUser(Integer id) {
		Optional<User>result =repo.findById(id);
		if(result.isPresent()) {
			User user=result.get();
			UserDTO userdto=new UserDTO();
			userdto.setName(user.getName());
			userdto.setAge(user.getAge());
			return userdto;
		}
		return null;
	}
	
}
