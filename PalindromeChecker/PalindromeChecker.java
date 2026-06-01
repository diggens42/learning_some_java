package PalindromeChecker;
import java.util.NoSuchElementException;
import java.util.Scanner;
public class PalindromeChecker {

	public boolean checkForPalindrome(String s) {
		for (int i = 0; i < s.length() / 2; i++) {
			if (s.charAt(i) != s.charAt(s.length() - i - 1)) {
				return (false);
			}
		}
		return (true);
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = "";
		try {
			s = scan.nextLine();
		} catch (NoSuchElementException e) {
			System.err.println("Kein Eingabe erhalten");
			System.exit(-1);
		}
		scan.close();
		System.out.println(s);
		String rev = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			rev += s.charAt(i);
		}
		System.out.println(rev);

		PalindromeChecker checker = new PalindromeChecker();
		if (checker.checkForPalindrome(s)) {
			System.out.println(s + " ist ein Palindrom");
		} else {
			System.out.println(s + " ist kein Palindrom");
		}
	}


}
