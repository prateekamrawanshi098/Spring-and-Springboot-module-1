package in.spring.databaseapp.dto;

public class UserDTO {

	private String name;
	private int age;

	public UserDTO(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	public UserDTO() {

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "UserDTO [name=" + name + ", age=" + age + "]";
	}
}
