package unCheckedException;

import java.util.Arrays;
import java.util.Scanner;

public class UnderstandingTryWithMultipleCatchProgram2 {
	public static void main(String[] args) {
		System.out.println("main() method started");
		Scanner sc = new Scanner(System.in);
		String s1 = "BasketBall";
		String[] s2 = { "RCB", "MI", "CSK", "KKR" };
		System.out.println("1. Extract a character from a String: " + s1);
		System.out.println("2. Extract a value from a Array: " + Arrays.toString(s2));
		System.out.println("Enter a choice: ");
		int choice = sc.nextInt();
		try {
			switch (choice) {
			case 1: {
				System.out.println("Enter the index to fetch a character from String: " + s1);
				int index = sc.nextInt();
				System.out.println("Extracted Character: " + s1.charAt(index));
				break;
			}
			case 2: {
				System.out.println("Enter the index to fetch a value from Array: " + Arrays.toString(s2));
				int index = sc.nextInt();
				System.out.println("Extracted value: " + s2[index]);
				break;
			}
			default:
				System.out.println("Invalid Choice!!!!");
			}
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println("StringIndexOutOfBoundsException Handled");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException Handled");
		} catch (IndexOutOfBoundsException e) {
			System.out.println("IndexOutOfBoundsException Handled");
		}
		System.out.println("main() method ended");
	}
}