package exceptionPropogation;

public class ExceptionPropogationWithHandlingMechanism {
	public static void main(String[] args) {
		System.out.println("main() method started");
		try {
			division(10, 0);
		} catch (ArithmeticException e) {
			System.out.println("Arithmetic Exception Handled in main() method");
		}
		System.out.println("main() method ended");
	}

	public static void division(int a, int b) {
		System.out.println("division() method started");
		System.out.println(a / b);
		System.out.println("division() method started");
	}
}