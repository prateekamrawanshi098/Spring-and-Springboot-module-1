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

		UserNameAgeProjection obj = serv.getAgeNameByMail("vijay@gmail.com");
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
	}

}
