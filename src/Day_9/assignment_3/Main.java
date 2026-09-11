package Day_9.assignment_3;
import java.util.*;
/*
 * 
Assignment 3 — Unchecked Exception (Negative Number)
Define your exception class
Define exception class InvalidNumberException
(InvalidNumberException.java)
This should be an unchecked exception.

Define a class
Define class NumberValidator
(NumberValidator.java)
In this class define method:
void checkNumber(int num)
Instructions:
• If number is negative, raise exception with message:
Number cannot be negative
• If number is positive, print:
Valid number
• This method should not handle the exception.

Define main class
Define class NumberApp
(NumberApp.java)
In this class:
• Accept a number from user
• Pass it to checkNumber() method
• Do not handle the exception.
Observe what happens when negative number is entered.

 */
public class Main {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		
		NumberValidator n1 = new NumberValidator();
		n1.check_Number(n);
	}
}

// in unchecked its not necessary to use handle or declare exception jvm will handle at runtime...