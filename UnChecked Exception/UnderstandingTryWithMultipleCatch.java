package unCheckedException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UnderstandingTryWithMultipleCatch {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("****Division****");
		try {
			System.out.println("Enter Numerator: ");
			int numerator = sc.nextInt();
			System.out.println("Enter Denominator: ");
			int denominator = sc.nextInt();
			System.out.println("Quotient: " + (numerator / denominator));
		} catch (ArithmeticException e) {
			System.out.println("Denominator is zero & can't divide any number by zero");
			System.out.println("Arithmetic Exception Handled");
		} catch (InputMismatchException e) {
			System.out.println("Input type doesn't matches, Please provide proper type of input.");
			System.out.println("Input Mismatch Exception Handled");
		}
	}
}