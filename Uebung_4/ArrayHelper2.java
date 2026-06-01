public class ArrayHelper2 {
	
	public static void printElements(int[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.println("Element [" + i + "] is " + array[i]);
		}
	}

	public static int max(int[] array) {
		int max = array[0];
		for(int i = 1; i < array.length; i++) {
			if (array[i] > max) {
				max = array[i];
			}
		}
		return (max);
	}

	public static int min(int[] array) {
		int max = array[0];
		for(int i = 1; i < array.length; i++) {
			if (array[i] > max) {
				max = array[i];
			}
		}
		return (max);
	}

	public static double average(int[] array) {
		double sum = 0;
		for (int i = 0; i < array.length; i++) {
			sum += array[i];
		}
		return (sum / array.length);
	}

	public static int[] reverse(int[] array){
		int[]res = new int[array.length];
		for (int i = 0; i < array.length; i++) {
			res[i] = array[array.length - 1 - i];
		}
		return res;
	}

	public static boolean contains(int[] array, int value){
		for (int i =0; i < array.length; i++){
			if (array[i] == value) {
				return true;
			}

		}
		return false;
	}

	public static int lastIndexOf(int[]array, int value){
		int index = -1;
		for (int i = 0; i < array.length; i++) {
			if (array[i] == value) {
				index = i;
			}
		}
		return (index);
	}

	public static int range(int []array) {
		return (max(array) - min(array) + 1);
	}

	public static int CountInRange(int [] array, int low, int high) {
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
			if (!array[i].equals(array[array.length - i - 1])) {
				return false;
			}
		}
		return (true);
	}

	public static boolean isSorted(double[] array) {
		
		for (int i = 0; i < array.length - 1; i++){
			if (array[i] > array[i + 1]) {
				return false;
			}
		}
		return true;
	}

	public static int longestSortedSequence(int[] array) {
		if (array.length == 0){
			return (0);
		}
		int longest = 1;
		int current = 1;
		for (int i = 1; i < array.length; i++) {
			if (array[i] >= array[i - 1]) {
				if (array[i] >= array[i-1]){
					current++;
				} else {
					current = 1;
				}
				if (current > longest) {
					longest = current;
				}
			}
		}
		return longest;
	}


	public static void main(String[]args){
		int[] al = {8, 3, -5, 7, 2, 4};
		printElements(al);

	}
}
