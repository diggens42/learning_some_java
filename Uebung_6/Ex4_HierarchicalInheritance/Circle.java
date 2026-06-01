package Ex4_HierarchicalInheritance;

public class Circle extends Shape {
	private int diameter;

	public Circle(int diameter) {
		this.diameter = diameter;
	}

	@Override
	public void draw() {
		int radius = diameter / 2;
		for(int i = 0; i <= diameter; i++){
			for(int j = 0; j <= diameter; j++){
				double distance = Math.sqrt(Math.pow(i - radius, 2) + Math.pow(j - radius, 2));
				if (distance <= radius)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}

}