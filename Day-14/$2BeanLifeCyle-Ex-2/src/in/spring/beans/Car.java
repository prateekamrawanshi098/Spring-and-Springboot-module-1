package in.spring.beans;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Car implements InitializingBean,DisposableBean{
	
	private String model;
	
	public Car() {
		System.out.println("Car bean created ...");
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		System.out.println("Car model injected ...");
		this.model = model;
	}
	
	public void drive() {
		System.out.println("Car is runing ...");
	}

	@Override
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Car started ...");
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Car stopped ...");
		
	}

}
