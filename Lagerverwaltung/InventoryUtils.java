package Lagerverwaltung;

public class InventoryUtils {
	public static void printProducts(Product[] products){
		for (int i = 0; i < products.length; i++) {
			products[i].toString();
		}
	}

	public static int countLowStock(Product[] products, int limit) {
		int count = 0;
		for (int i = 0; i < products.length; i++) {
			if (products[i].getQuantity() <= limit) {
				count++;
			}
		}
		return count;
	}
}
