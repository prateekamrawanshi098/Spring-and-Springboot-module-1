package in.spring.beans;

public class Student {
	
	private int roll;
	private String name;
	public Student(int roll, String name) {
		this.roll = roll;
		this.name = name;
		System.out.println("Student bean created");
	}
	
	public void display() {
		System.out.println("Roll "+roll);
		System.out.println("name "+name);
	}

}
