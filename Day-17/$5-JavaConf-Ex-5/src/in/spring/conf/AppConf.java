package in.spring.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import in.spring.beans.Student;

@Configuration
public class AppConf {

	@Bean
	@Scope("prototype")
	public Student student() {
		return new Student();
	}
}
