package Lagerverwaltung;

public class Product {
	private int id;
	private String name;
	private int quantity;


	public Product(int id, String name, int quantity) {
		this.id = id;
		this.name = name;
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return ("ID: " + this.id + " | " + "Name: " + this.name + " | " + "Menge: " + this.quantity);
	}

	public int getQuantity(){
		return this.quantity;
	}


	public static void main(String[] args) {
		Product[] products = new Product[5];
		products[0] = new Product(1, "Tastatur", 123);
		products[1] = new Product(2, "Maus", 5);
		products[2] = new Product(3, "Laptop", 5);
		products[3] = new Product(4, "Bildschirm", 4);
		products[4] = new Product(5, "Tablet", 22);

		InventoryUtils.printProducts(products);

		for (int i = 0; i < products.length; i++) {
			if (products[i].getQuantity() < 5) {
				products[i].toString();
			}
		}

		int totalQuant = 0;
		for (int i = 0; i < products.length; i++) {
			totalQuant += products[i].getQuantity();
		}
		if (totalQuant < 20) {
			System.out.println("Gesamtbestand kritisch");
		}
	}
}
