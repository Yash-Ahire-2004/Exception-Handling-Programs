package unCheckedException;

public class FinallyWhenExceptionHasGeneratedAndHandled {

	static String s;

	public static void main(String[] args) {
		System.out.println("main() method started");
		System.out.println(s);
		try {
			System.out.println(s.charAt(1));
		} catch (NullPointerException e) {
			System.out.println("NullPointerException Handled");
		} finally {
			System.out.println("Finally Block Executed");
		}
		System.out.println("main() method ended");
	}
}