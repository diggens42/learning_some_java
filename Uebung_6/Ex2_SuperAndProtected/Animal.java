package Ex2_SuperAndProtected;

public class Animal {
	protected String name;
	private int age;

	public Animal(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public void makeSound(){
		System.out.println(this.name + " makes a sound");
	}

	public void getInfo(){
		System.out.println(name + ", age: " + age);
	}

	public int getAge(){
		return this.age;
	}

	public static void main(String[] args){
		Dog dog = new Dog("Rex", 5, "German Shepherd");
		Cat cat = new Cat("Whiskers", 3, true);

		dog.makeSound();
		dog.getInfo();
		cat.makeSound();
		cat.getInfo();
	}
}
