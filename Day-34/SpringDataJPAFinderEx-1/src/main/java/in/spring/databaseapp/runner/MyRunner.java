package in.spring.databaseapp.runner;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.spring.databaseapp.entity.User;
import in.spring.databaseapp.service.UserService;

@Component
public class MyRunner implements CommandLineRunner {

	private UserService userService;

	public MyRunner(UserService userService) {
		super();
		this.userService = userService;
	}

	@Override
	public void run(String... args) throws Exception {

		Optional<User> user = userService.findByName("Amit");
		System.out.println(user.get());

		List<User> userList = userService.findByNameOrEmail("Dheeraj", "chetan@gmail.com");
		System.out.println(userList);

		List<User> uList = userService.findByEmailEndingWith("com");
		System.out.println(uList);

		List<User> list = userService.findByAgeGreaterThan(30);
		System.out.println(list);
	}
}
