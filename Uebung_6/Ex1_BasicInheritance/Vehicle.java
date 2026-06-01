package Ex1_BasicInheritance;

public class Vehicle {
	protected String brand;
	protected int maxSpeed;

	public Vehicle(String brand, int maxSpeed) {
		this.brand = brand;
		this.maxSpeed = maxSpeed;
	}

	public void describe() {
		System.out.println("Vehicle: " + this.brand + ", Max Speed: " + this.maxSpeed + " km/h");
	}

	public static void main(String[] args) {
		Vehicle vehicle = new Vehicle("Generic", 100);
		Car car = new Car("BMW", 250, 4);
		Motorcycle motorcycle = new Motorcycle("Harley", 180, false);

		vehicle.describe();
		car.describe();
		motorcycle.describe();
	}
}


