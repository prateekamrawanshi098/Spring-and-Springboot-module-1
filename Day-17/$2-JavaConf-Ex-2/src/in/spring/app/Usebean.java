package in.spring.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.beans.AppConf;

public class Usebean {
	
	public static void main(String[] args) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(AppConf.class);
		container.close();
	}
}
