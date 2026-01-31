package customException;

public class BankAccount {

	double balance;

	public BankAccount(double balance) throws InsufficientBankBalance {
		if (balance < 500.0) {
			throw new InsufficientBankBalance(balance + " is less than minimum balance : 500.0");
		} else {
			this.balance = balance;
		}
	}
}