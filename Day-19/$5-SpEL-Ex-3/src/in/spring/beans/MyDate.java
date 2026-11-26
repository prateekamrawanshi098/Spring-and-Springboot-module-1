package in.spring.beans;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MyDate {
	
	@Value("#{new java.util.Date()}")
	private Date currDate;
	
	public void showDate() {
		System.out.println("Today's Date is "+currDate);
	}

}
