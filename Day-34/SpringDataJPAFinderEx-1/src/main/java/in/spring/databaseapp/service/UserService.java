package in.spring.databaseapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import in.spring.databaseapp.entity.User;
import in.spring.databaseapp.repository.UserRepository;

@Service
public class UserService {

	private UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
		System.out.println(userRepository.getClass().getName());
	}

	public Optional<User> findByName(String name) {
		return userRepository.findByName(name);
	}

	public List<User> findByNameOrEmail(String name, String email) {
		return userRepository.findByNameOrEmail(name, email);
	}

	public List<User> findByEmailEndingWith(String email) {
		return userRepository.findByEmailEndingWith(email);
	}

	public List<User> findByAgeGreaterThan(int age) {
		return userRepository.findByAgeGreaterThan(age);
	}

	public Long countByEmialIsNull() {
		return userRepository.countByEmailIsNull();
	}

}
