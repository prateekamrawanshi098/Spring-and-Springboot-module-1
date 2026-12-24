package in.spring.databaseapp.runner;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.spring.databaseapp.entity.User;
import in.spring.databaseapp.service.UserService;

@Component
public class MyRunner implements CommandLineRunner {

	private UserService serv;

	public MyRunner(UserService serv) {
		super();
		this.serv = serv;
	}

	@Override
	public void run(String... args) throws Exception {

		List<User> allUsers = serv.getAllUserAsc();
		for (User u : allUsers) {
			System.out.println(u);
		}

		List<User> allUser = serv.getAllUserdesc();
		for (User u : allUser) {
			System.out.println(u);

		}

	}
}
