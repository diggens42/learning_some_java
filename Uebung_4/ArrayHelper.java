/**
 * @author F.Wahl
 */
public class ArrayHelper {

    public static void printElements(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("Element [" + i + "] is " + array[i]);
        }
    }

    public static int max(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public static int min(int[] array) {
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    public static double average(int[] array) {
        double sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return sum / array.length;
    }

    public static int[] reverse(int[] array) {
        int[] result = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[array.length - 1 - i];
        }
        return result;
    }

    public static boolean contains(int[] array, int value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return true;
            }
        }
        return false;
    }

    public static int lastIndexOf(int[] array, int value) {
        int index = -1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                index = i;
            }
        }
        return index;
    }

    public static int range(int[] array) {
        return max(array) - min(array) + 1;
    }

    public static int countInRange(int[] array, int low, int high) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= low && array[i] <= high) {
                count++;
            }
        }
        return count;
    }

    public static boolean isPalindrome(String[] array) {
        for (int i = 0; i < array.length / 2; i++) {
            if (!array[i].equals(array[array.length - 1 - i])) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSorted(double[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static int longestSortedSequence(int[] array) {
        if (array.length == 0) {
            return 0;
        }
        int longest = 1;
        int current = 1;
        for (int i = 1; i < array.length; i++) {
            if (array[i] >= array[i - 1]) {
                current++;
            } else {
                current = 1;
            }
            if (current > longest) {
                longest = current;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        // Task 1.1
        System.out.println("=== Task 1.1 ===");
        int[] a1 = {8, 3, -5, 7, 2, 4};
        printElements(a1);

        // Task 1.2
        System.out.println("\n=== Task 1.2 ===");
        int[] a2 = {8, 3, 5, 7, 2, 4};
        System.out.println(max(a2));

        // Task 1.3
        System.out.println("\n=== Task 1.3 ===");
        int[] a3 = {8, 3, 5, 7, 2, 4};
        int[] a4 = {15, 22, 8, 19, 31};
        int[] a5 = {3, 100000, 5, -29, 4};
        System.out.println(min(a3));
        System.out.println(min(a4));
        System.out.println(min(a5));

        // Task 1.4
        System.out.println("\n=== Task 1.4 ===");
        int[] a6 = {1, -2, 4, -4, 9, -6, 16, -8, 25, -10};
        System.out.println(average(a6));

        // Task 1.5
        System.out.println("\n=== Task 1.5 ===");
        int[] array123 = {1, 2, 3, 4, 5};
        printElements(reverse(array123));

        // Task 1.6
        System.out.println("\n=== Task 1.6 ===");
        int[] array456 = {4, 5, 6, 7, 8};
        System.out.println(contains(array456, 5));

        // Task 1.7
        System.out.println("\n=== Task 1.7 ===");
        int[] a7 = {35, 17, 101, 72, 5, 17, 29};
        System.out.println(lastIndexOf(a7, 17));
        System.out.println(lastIndexOf(a7, 41));

        // Task 1.8
        System.out.println("\n=== Task 1.8 ===");
        int[] a8 = {8, 3, 5, 7, 2, 4};
        int[] a9 = {15, 22, 8, 19, 31};
        int[] a10 = {3, 100000, 5, -29, 4};
        int[] a11 = {100, 5};
        int[] a12 = {41, 41};
        int[] a13 = {31};
        System.out.println(range(a8));
        System.out.println(range(a9));
        System.out.println(range(a10));
        System.out.println(range(a11));
        System.out.println(range(a12));
        System.out.println(range(a13));

        // Task 1.9
        System.out.println("\n=== Task 1.9 ===");
        int[] a14 = {14, 1, 22, 17, 36, 7, -43, 5};
        System.out.println(countInRange(a14, 3, 17));

        // Task 1.10
        System.out.println("\n=== Task 1.10 ===");
        String[] words = {"alpha", "beta", "gamma", "delta", "gamma", "beta", "alpha"};
        System.out.println(isPalindrome(words));

        // Task 1.11
        System.out.println("\n=== Task 1.11 ===");
        double[] d1 = {16.5, 12.4, 9.3, 7.2, 22.1, 14.0};
        double[] d2 = {1.5, 4.3, 7.0, 19.5, 25.1, 46.2};
        System.out.println(isSorted(d1));
        System.out.println(isSorted(d2));

        // Task 1.12
        System.out.println("\n=== Task 1.12 ===");
        int[] array1 = {3, 8, 10, 1, 9, 14, -3, 0, 14, 207, 56, 98, 12};
        int[] array2 = {17, 42, 3, 5, 5, 5, 8, 2, 4, 6, 1, 19};
        System.out.println(longestSortedSequence(array1));
        System.out.println(longestSortedSequence(array2));
    }
}
