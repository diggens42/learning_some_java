package Ex2_SuperAndProtected;

public class Cat extends Animal {
	private boolean isIndoor;

	public Cat(String name, int age, boolean isIndoor){
		super(name, age);
		this.isIndoor = isIndoor;
	}

	@Override
	public void makeSound(){
		System.out.println(this.name + "says: Meow!");
	}

	// @Override
	public void getInfo(){
		super.getInfo();
		System.out.println("Indoor status: " + isIndoor);
	}
	
}
