package unCheckedException;

import java.util.Scanner;

public class TryCatchBlockButCatchIsNotSuitable {
	public static void main(String[] args) {
		System.out.println("main() method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of a & b to claculate a/b: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		try {
			System.out.println(a / b);
		} catch (ClassCastException e) {
			System.out.println("can't divide a number by zero");
			System.out.println("ArithmeticException Handled");
		}
		System.out.println("main() method ended");
	}
}