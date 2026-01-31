package printStackTrace;

public class PrintStackTraceMethod {
	public static void main(String[] args) {
		System.out.println("main() method started");
		try {
			division(10, 0);
		} catch (ArithmeticException e) {
			e.printStackTrace();
		}
		System.out.println("main() method ended");
	}

	public static void division(int a, int b) {
		System.out.println("division() method started");
		System.out.println(a / b);
		System.out.println("division() method started");
	}
}