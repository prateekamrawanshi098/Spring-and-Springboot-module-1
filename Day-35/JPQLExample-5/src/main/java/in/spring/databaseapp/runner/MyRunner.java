package in.spring.databaseapp.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.spring.databaseapp.entity.UserNameAgeProjection;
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

		int count =serv.UpdateNameAge(101, "Juhi", 23);
		System.out.println(count);
	}

}
