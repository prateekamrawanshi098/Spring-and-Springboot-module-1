package in.spring.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.MyComponent;
import in.spring.config.AppConfig;

public class UseBean {
	
	public static void main(String[] args) {
		ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
		MyComponent math=container.getBean(MyComponent.class);
		math.dispaly();
	}
}
