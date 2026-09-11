package Daily_Coding_Practice.Exception.Question_1;

public class PassWordValidator  {
	
	public void check_string(String s) throws InvalidPasswordFormat {
	    
		if(s.length()<8) {
			throw new InvalidPasswordFormat("Invalid format");
		}
		
		System.out.println("Password accepted");
	}
}
