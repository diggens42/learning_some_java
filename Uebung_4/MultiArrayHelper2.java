public class MultiArrayHelper2 {

	public static void printMatrix(int[][] matrix) {
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				if (j > 0) {
					System.out.print(" ");
				}
				System.out.print(matrix[i][j]);
			}
			System.out.println();
		}
	}

	public static int[][] matrixAdd(int[][] a, int[][]b) {
		int[][] res = new int[a.length][a[0].length];
		for (int i = 0; i < a.length; i++){
			for (int j = 0; j < a[i].length; j++) {
				res[i][j] = a[i][j] + b[i][j];
			}
		}
		return res;
	}

	public static void main(String[] args) {

	}
}
