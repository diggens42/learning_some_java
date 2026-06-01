package folder;

public class Picture {
	public static void main(String[] args) {
		//Exercise 3.1
		int row = 0;
		int size = 6;
		while (row < size) {
			int col = 0;
			while (col < row) {
				System.out.print(". ");
				col++;
			}
			while (col < size) {
				System.out.print("* ");
				col++;
			}
			System.out.println();
			row++;
		}
		System.out.println();
		//Exercise 3.2

		int row2 = 0;
		int size2 = 7;

		while (row2 < size2) {
			int col2 = 0;
			while (col2 < size2) {
				if (col2 == row2 || col2 == size2 - 1 - row2) {
					System.out.print("* ");
				} else {
					System.out.print(". ");
				}
				col2++;
			}

			System.out.println();
			row2++;
		}
	}
}
