package in.spring.beans;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Car  {
	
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

	@PostConstruct
	public void stopCar()  {
		// TODO Auto-generated method stub
		System.out.println("Car started ...");
	}

	@PreDestroy
	public void startCar() {
		// TODO Auto-generated method stub
		System.out.println("Car stopped ...");
		
	}

}
