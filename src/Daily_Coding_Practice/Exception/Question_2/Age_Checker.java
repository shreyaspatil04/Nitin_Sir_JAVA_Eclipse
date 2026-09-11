package Daily_Coding_Practice.Exception.Question_2;

public class Age_Checker {

	public void Check_your_Age(int age) throws Invalid_Age_Exception{
		if(age < 18) {
			throw new Invalid_Age_Exception("Your age is not valid...");
		}
			
			System.out.println("Valid age...");
	}
  }
