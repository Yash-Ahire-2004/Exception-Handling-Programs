package exceptionPropogation;

public class ExceptionPropogationWithoutHandlingMechanism {
	public static void main(String[] args) {
		System.out.println("main() method started");
		division(10, 0);
		System.out.println("main() method ended");
	}

	public static void division(int a, int b) {
		System.out.println("division() method started");
		System.out.println(a / b);
		System.out.println("division() method started");
	}
}