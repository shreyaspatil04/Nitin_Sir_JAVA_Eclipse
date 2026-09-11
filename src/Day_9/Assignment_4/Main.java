package Day_9.Assignment_4;

import java.util.Scanner;

/*
 * 
Assignment 4 — Password Validation (Unchecked Exception)
Define exception class
Define exception class WeakPasswordException
(WeakPasswordException.java)
This should be an unchecked exception.


Define a class
Define class PasswordValidator
(PasswordValidator.java)
In this class define method:
void validatePassword(String password)
Instructions:
• If password length is less than 8 characters, raise exception with message:
Weak password. Minimum length is 8
• If password is valid print:
Password accepted
• This method should not handle the exception.

Define main class
Define class PasswordApp
(PasswordApp.java)
In this class:
• Accept password from user
• Call validatePassword() method
• Handle the exception using try–catch block.

 */
public class Main {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter password...");
		String password = sc.nextLine();
		PasswordValidator p1 = new PasswordValidator();
		
		try {
		 p1.validatePassword(password);
		 
		}catch(WeakPasswordException e){
			System.out.println(e);
		}	
	}
}
