package Day_9.assignment_3;

public class NumberValidator {
	
	void check_Number(int num) /*throws InvalidNumberException */{
		
		if(num < 0) {
			throw new  InvalidNumberException("Number cannot be Negative....");
		}
		
		System.out.println("Valid number");
	}
}
