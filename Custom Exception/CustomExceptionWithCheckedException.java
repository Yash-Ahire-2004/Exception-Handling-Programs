package customException;

public class CustomExceptionWithCheckedException {
	public static void main(String[] args) throws InsufficientBankBalance {
		BankAccount b1 = new BankAccount(700.0);
		System.out.println(b1);
		System.out.println(b1.balance);

		BankAccount b2 = new BankAccount(421.0);
		System.out.println(b2);
		System.out.println(b2.balance);
	}
}