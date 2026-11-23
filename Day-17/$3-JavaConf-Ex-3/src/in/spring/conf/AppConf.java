package in.spring.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.spring.beans.Car;
import in.spring.beans.Student;

@Configuration
public class AppConf {
	@Bean(name = "gadi")
	public Car car() {
		return new Car();
	}
	@Bean(name="chhatra")
	public Student student() {
		return new Student();
	}
}
