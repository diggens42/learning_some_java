package Ex1_BasicInheritance;

public class Car extends Vehicle {
	public int numDoors;

	public Car(String brand, int maxSpeed, int numDoors) {
		super(brand, maxSpeed);
		this.numDoors = numDoors;
	}

	@Override
	public void describe(){
		System.out.println("Vehicle: " + this.brand + ", Max Speed: " + this.maxSpeed + " km/h, Number of doors: " + this.numDoors);
	}
}
