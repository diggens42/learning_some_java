package Ex3_MultilevelInheritance;

public class Person {
	protected String name;
	protected int age;

	public Person(String name, int age){
		this.name = name;
		this.age = age;
	}

	public String getRole(){
		return "Person";
	}

	public void introduce(){
		System.out.println("Hi, I'm " + this.name + ", age " + this.age + ", Role: " + this.getRole());
	}


	public static void main(String[] args){
		Person person = new Person("Alice", 30);
		Employee employee = new Employee("Bob", 25, "E001");
		Manager manager = new Manager("Carol", 40, "E002", "Engineering");

		person.introduce();
		employee.introduce();
		manager.introduce();

		employee.work();
		manager.work();
		manager.manage();
	}
}
