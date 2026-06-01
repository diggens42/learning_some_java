public class Calculator_1 {
	

	public static void main(String[] args) {
		
		if (args.length < 1) {
			System.exit(-1);
		}
		String fn = args[0];

		if (fn.equals("sum")) {
			int[] numbers = parseNumbers(args);
			if (numbers.length < 2) {
				System.exit(-3);
			}
			System.out.println(sum(numbers));
		} else if (fn.equals("fact")) {
			if (args.length != 2) {
				System.exit(-3);
			}
			System.out.println(fact(Integer.parseInt(args[1])));
		} else if (fn.equals("fib")) {

		} else if (fn.equals("xor")) {

		}
	}

	public static int sum(int[] numbers) {
		if (numbers.length < 2) {
			System.exit(-3);
		}
		int sum = 0;
		for (int i = 0; i < numbers.length; i++) {
			sum = sum + numbers[i];
		}

		return (sum);
	}

	public static int fact(int number){
		if (number < 1){
			System.out.println("Number has to be positive");
		}
		int fact = number;
		number--;
		while(number > 0) {
			fact = fact * number;
			number--;
		}
		return(fact);
	}

	public static int fib(int number) {
		int fib = 0;

		return (fib);
	}

	public static int[] parseNumbers(String[] args){
		int[] numbers = new int[args.length - 1];
		for (int i = 1; i < args.length; i++) {
			numbers[i - 1] = Integer.parseInt(args[i]);
		}
		return (numbers);
	}
}
