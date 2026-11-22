package in.spring.beans;

public class Car {
	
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
	
	public void startCar() {
		System.out.println("Car started ...");
	}
	
	public void stopCar() {
		System.out.println("Car stopped ...");
	}
	
	public void drive() {
		System.out.println("Car is runing ...");
	}

}
