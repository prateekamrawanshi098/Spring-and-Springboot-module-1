package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MyComponent {

	
	@Value("#{myMath.add(10,20)}")
	private int result;

	public void dispaly() {
		System.out.println("sum is "+result);
	}

	
}
