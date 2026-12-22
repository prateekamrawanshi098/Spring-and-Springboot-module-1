package in.spring.databaseapp.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.spring.databaseapp.dto.UserDTO;
import in.spring.databaseapp.entity.User;
import in.spring.databaseapp.entity.service.UserService;

@Component
public class MyRunner implements CommandLineRunner {

	private UserService serv;

	public MyRunner(UserService serv) {
		super();
		this.serv = serv;
	}

	@Override
	public void run(String... args) throws Exception {

		User u1 = new User("Sachin", 34, "sac@gmail.com");
		User u2 = new User("Deepak", 25, "deep@gmail.com");

		serv.saveUser(u1);
		serv.saveUser(u2);

		System.out.println("user saved successfully");
		UserDTO userDTO = serv.getUser(2);
		System.out.println(userDTO);

	}

}
