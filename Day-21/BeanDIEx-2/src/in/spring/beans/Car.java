package in.spring.beans;

public class Car {
	
	private String name;
	
	public Car(String name) {
		this.name=name;
		System.out.println("Car bean created ...");
	}
	
	public String getName() {
		return name;
	}

}
