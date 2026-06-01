/**
 * @author F.Wahl
 */
public class MultiArrayHelper {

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

    public static int[][] matrixAdd(int[][] a, int[][] b) {
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    public static boolean isMagicSquare(int[][] matrix) {
        int n = matrix.length;

        int magicSum = 0;
        for (int j = 0; j < n; j++) {
            magicSum += matrix[0][j];
        }

        for (int i = 1; i < n; i++) {
            int rowSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += matrix[i][j];
            }
            if (rowSum != magicSum) {
                return false;
            }
        }

        for (int j = 0; j < n; j++) {
            int colSum = 0;
            for (int i = 0; i < n; i++) {
                colSum += matrix[i][j];
            }
            if (colSum != magicSum) {
                return false;
            }
        }

        int diagSum1 = 0;
        for (int i = 0; i < n; i++) {
            diagSum1 += matrix[i][i];
        }
        if (diagSum1 != magicSum) {
            return false;
        }

        int diagSum2 = 0;
        for (int i = 0; i < n; i++) {
            diagSum2 += matrix[i][n - 1 - i];
        }
        if (diagSum2 != magicSum) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        // Task 2.1
        System.out.println("=== Task 2.1 ===");
        int[][] matrix = {{1, 2, 3},
                           {4, 5, 6},
                           {7, 8, 9}};
        printMatrix(matrix);

        // Task 2.2
        System.out.println("\n=== Task 2.2 ===");
        int[][] a = {{3, 2},
                      {0, 1}};
        int[][] b = {{1, 3},
                      {2, 0}};
        int[][] c = matrixAdd(a, b);
        printMatrix(c);

        // Task 2.3
        System.out.println("\n=== Task 2.3 ===");
        int[][] magicSquare = {{8, 1, 6},
                                {3, 5, 7},
                                {4, 9, 2}};
        int[][] magicSquare2 = {{2, 7, 6},
                                 {9, 5, 1},
                                 {4, 3, 8}};
        int[][] notMagicSquare = {{1, 2, 3},
                                   {4, 5, 6},
                                   {7, 8, 9}};
        System.out.println(isMagicSquare(magicSquare));
        System.out.println(isMagicSquare(magicSquare2));
        System.out.println(isMagicSquare(notMagicSquare));
    }
}
