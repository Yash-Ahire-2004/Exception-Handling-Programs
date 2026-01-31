package customException;

public class InsufficientBankBalance extends Exception {
	public InsufficientBankBalance(String s) {
		super(s);
	}
}