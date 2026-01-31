package customException;

public class VotingSystem {
	public static void validateAge(int age) {
		if(age>=18) {
			System.out.println("Eligible for Voting!!!!");
		}
		else {
			throw new InvalidAgeException(age + " is less than 18, can't vote!!!");
		}
	}
}