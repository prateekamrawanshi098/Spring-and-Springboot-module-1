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

		int pageNo=0;
		while(true) {
		List<User> allUser = serv.getAllUsersPaginated(pageNo);
		if(allUser.size()==0)
			break;
		System.out.println("page No : "+(pageNo+1));
		System.out.println("--------------------------------------------------");
		for (User u : allUser) {
			System.out.println(u);
		}
		pageNo++;
	

	}
}
	
}
