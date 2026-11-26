package in.spring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MyMath {
	@Value("#{T(java.lang.Math).PI}")
	private double pi;
	
	public MyMath() {
		System.out.println("MyMath bean created .....");
	}

	public void dispaly() {
		System.out.println(pi);
	}

}
