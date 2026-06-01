/**
 * @author Frederic Wahl
 */
public class Calculator {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.exit(-1);
        }

        String function = args[0];

        if (function.equals("sum")) {
            if (args.length < 2) {
                System.exit(-3);
            }
            int[] numbers = parseOperands(args);
            System.out.println(sum(numbers));
        } else if (function.equals("fact")) {
            if (args.length != 2) {
                System.exit(-3);
            }
            int number = Integer.parseInt(args[1]);
            System.out.println(fact(number));
        } else if (function.equals("fib")) {
            if (args.length != 2) {
                System.exit(-3);
            }
            int number = Integer.parseInt(args[1]);
            System.out.println(fib(number));
        } else if (function.equals("XOR")) {
            if (args.length < 2) {
                System.exit(-3);
            }
            int[] numbers = parseOperands(args);
            System.out.println(xor(numbers));
        } else {
            System.exit(-2);
        }
    }

    public static int[] parseOperands(String[] args) {
        int[] numbers = new int[args.length - 1];
        for (int i = 1; i < args.length; i++) {
            numbers[i - 1] = Integer.parseInt(args[i]);
        }
        return numbers;
    }

    public static int sum(int[] numbers) {
        int total = 0;
        int i = 0;
        do {
            total += numbers[i];
            i++;
        } while (i < numbers.length);
        return total;
    }

    public static int fact(int number) {
        int result = 1;
        for (int i = 2; i <= number; i++) {
            result *= i;
        }
        return result;
    }

    public static int fib(int number) {
        int prev = 0;
        int curr = 1;
        int next = 1;
        for (; next < number; ) {
            prev = curr;
            curr = next;
            next = prev + curr;
        }
        if (Math.abs(curr - number) <= Math.abs(next - number)) {
            return curr;
        }
        return next;
    }

    public static boolean xor(int[] numbers) {
        boolean result = toBoolean(numbers[0]);
        for (int i = 1; i < numbers.length; i++) {
            result = result ^ toBoolean(numbers[i]);
        }
        return result;
    }

    public static boolean toBoolean(int i) {
        return i != 0;
    }
}
