package in.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.spring.repository.UserRepository;
import in.spring.services.PaymentService;

@Configuration
public class AppConfig {
	
	@Bean
	public UserRepository userRepository() {
		return new UserRepository();
	}
	
	@Bean
	public PaymentService paymentService() {
		return new PaymentService();
	}

}
