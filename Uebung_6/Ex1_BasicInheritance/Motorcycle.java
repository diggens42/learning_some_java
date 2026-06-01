package Ex1_BasicInheritance;

public class Motorcycle extends Vehicle {

	private boolean hasSideCar;
	
	public Motorcycle(String brand, int maxSpeed, boolean hasSideCar) {
		super(brand, maxSpeed);
		this.hasSideCar = hasSideCar;
	}

	@Override
	public void describe() {
		System.out.println("Vehicle: " + this.brand + ", Max Speed: " + this.maxSpeed + " km/h, Has a side car: " + this.hasSideCar);
	}
}
