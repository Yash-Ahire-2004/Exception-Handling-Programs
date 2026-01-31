package customException;

public class CustomExceptionWithUnCheckedException {
	public static void main(String[] args) {
		int age1 = 35;
		int age2 = 22;
		int age3 = 14;
		VotingSystem.validateAge(age1);
		VotingSystem.validateAge(age2);
		VotingSystem.validateAge(age3);
	}
}