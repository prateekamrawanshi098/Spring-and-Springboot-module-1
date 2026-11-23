package in.spring.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.spring.beans.Student;

@Configuration
public class AppConf {

	@Bean
	public Student student() {
		return new Student();
	}
}
