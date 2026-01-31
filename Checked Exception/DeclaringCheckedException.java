package checkedException;

public class DeclaringCheckedException {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("main() method start");
		for (int i = 0; i <= 10; i++) {
			System.out.println(i);
			Thread.sleep(1000);
		}
		System.out.println("main() method stops");
	}
}