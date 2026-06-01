package Ex3_MultilevelInheritance;

public class Employee extends Person {
	private String employeeId;

	public Employee(String name, int age, String employeeId) {
		super(name, age);
		this.employeeId = employeeId;
	}

	@Override
	public String getRole(){
		return "Employee";
	}

	public void work(){
		System.out.println(this.name + " is working. ID : " + this.employeeId);
	}
}
