package Day_9.Assignment_1;



public class AgeChecker {

	
	void Check_your_age(int age){
		AgeValidator a1 = new AgeValidator();
		try {
			a1.checkAge(age);
		}catch(InvalidAgeException e) {
			System.out.println(e);
		}finally {
			System.out.println("Done bro...");
		}
	}
	
}
