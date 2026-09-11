package Day_9.Assignment_4;

public class PasswordValidator  {
	
	void validatePassword(String password) /*throws RuntimeException */{
		
		if(password.length() < 8) {
			throw new WeakPasswordException("Weak password. Minimum length is 8");
		}
		
		System.out.println("Password accepted");
	}

	
}
