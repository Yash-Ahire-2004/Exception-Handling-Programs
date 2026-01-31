package checkedException;

public class UnderstandingCheckedException {
	public static void main(String[] args) {
		System.out.println("main() method start");
		for(int i=0;i<=10;i++) {
			System.out.println(i);
			//Thread.sleep(1000); //Unhandled Checked Exception i.e InterruptedException
		}
		System.out.println("main() method stops");
	}
}