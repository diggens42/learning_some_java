package Ex3_MultilevelInheritance;

public class Manager extends Employee{
	private String department;

	public Manager(String name, int age, String employeeId, String department) {
		super(name, age, employeeId);
		this.department = department;
	}

	@Override
	public String getRole(){
		return ("Manager of " + department);
	}

	public void manage(){
		System.out.println(this.name + " is managing the " + this.department + " department");
	}
		
}
