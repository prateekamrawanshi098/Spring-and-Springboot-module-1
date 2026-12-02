package in.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.spring.repository.UserRepository;
import in.spring.services.PaymentService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	
	@Bean
	public UserRepository userRepository() {
		return new UserRepository();
	}
	
	@Bean
	public PaymentService paymentService() {
		return new PaymentService();
	}


}
