package in.spring.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.MyMath;
import in.spring.config.AppConfig;

public class UseMyMath {
	
	public static void main(String[] args) {
		ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
		MyMath math=container.getBean(MyMath.class);
		math.dispaly();
	}
}
