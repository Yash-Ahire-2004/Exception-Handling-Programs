package unCheckedException;

import java.util.Scanner;

public class UnderstandingArithmeticException {
	public static void main(String[] args) {
		System.out.println("main() method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of a & b to claculate a/b: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println(a / b);
		System.out.println("main() method ended");
	}
}