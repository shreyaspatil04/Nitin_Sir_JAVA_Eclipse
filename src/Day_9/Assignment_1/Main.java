package Day_9.Assignment_1;

/*
 * Assignment 1 — Checked Exception (Voting Age)
Define your exception class
Define an exception class named InvalidAgeException
(InvalidAgeException.java)
This should be a checked exception.

Define a class
Define a class named AgeValidator
(AgeValidator.java)
In this class define a method:
void checkAge(int age)
Instructions for the method:
• The method should check the age passed to it.
• If age is less than 18, it should raise InvalidAgeException with message:
Age must be 18 or above
• If age is 18 or above, it should print:
Eligible for voting
• This method should not handle the exception.
________________________________________
Define another class
Define a class named AgeChecker
(AgeChecker.java)
In this class:
• Create an object of AgeValidator
• Call the checkAge() method
• Handle the exception using try–catch block
________________________________________
Define main class
Define class TestAgeApp
(TestAgeApp.java)
In this class:
• Accept age from user
• Pass the age to AgeChecker class to verify it.

 */
public class Main {

	public static void main(String[] args) {
		
		AgeChecker check = new AgeChecker();
		check.Check_your_age(12);
	}

}
