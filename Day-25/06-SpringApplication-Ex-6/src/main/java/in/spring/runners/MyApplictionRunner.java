package in.spring.runners;

import java.util.Set;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyApplictionRunner implements ApplicationRunner{

	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		Set<String> keySet=args.getOptionNames();
		
		System.out.println("Total args passes :"+keySet.size());
		for(String key:keySet) {
			System.out.println(key+":"+args.getOptionValues(key));
		}
	}

}
