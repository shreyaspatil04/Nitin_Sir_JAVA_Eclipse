package Day_9.Assignment_1;

public class AgeValidator {
	
	void checkAge (int age) throws InvalidAgeException{
		if(age < 18) {
			throw new InvalidAgeException("Age must be 18 or above");
		}
		
			System.out.println("Age is"+age);
		
	}
}
