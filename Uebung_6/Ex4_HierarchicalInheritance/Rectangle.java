package Ex4_HierarchicalInheritance;

public class Rectangle extends Shape{
	private int width;
	private int height;

	public Rectangle(int width, int height) {
		this.width = width;
		this.height = height;
	}

	@Override
	public void draw() {
		for(int i = 0; i < height; i++) {
			for(int j = 0; j < width; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
